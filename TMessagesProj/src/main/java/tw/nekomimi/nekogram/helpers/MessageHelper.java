package tw.nekomimi.nekogram.helpers;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

import androidx.core.content.FileProvider;

import com.radolyn.ayugram.proprietary.AyuMessageUtils;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BaseController;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserConfig;

import java.io.File;
import java.io.FileOutputStream;

import xyz.nextalone.nagram.NaConfig;


public class MessageHelper extends BaseController {
    public MessageHelper(int num) {
        super(num);
    }

    public static String getDCLocation(int dc) {
        switch (dc) {
            case 1:
            case 3:
                return "Miami";
            case 2:
            case 4:
                return "Amsterdam";
            case 5:
                return "Singapore";
            default:
                return "Unknown";
        }
    }

    public static String getDCName(int dc) {
        switch (dc) {
            case 1:
                return "Pluto";
            case 2:
                return "Venus";
            case 3:
                return "Aurora";
            case 4:
                return "Vesta";
            case 5:
                return "Flora";
            default:
                return "Unknown";
        }
    }

    // Ported from NagramX (tw.nekomimi.nekogram.helpers.MessageHelper):
    // resolves the local file path of a message, including the Ayu fallback
    // search for saved deleted/edited media.

    public static String getPathToMessage(MessageObject messageObject) {
        return getPathToMessage(messageObject, UserConfig.selectedAccount);
    }

    private static String getPathToMessage(MessageObject messageObject, int accountId) {
        String path = messageObject.messageOwner.attachPath;
        if (!TextUtils.isEmpty(path)) {
            File f = new File(path);
            if (!f.exists()) {
                path = null;
            }
        }
        if (TextUtils.isEmpty(path)) {
            path = FileLoader.getInstance(accountId).getPathToMessage(messageObject.messageOwner).toString();
            File f = new File(path);
            if (!f.exists() || f.getAbsolutePath().endsWith("/cache")) {
                path = null;
            }
            if (TextUtils.isEmpty(path) && (NaConfig.INSTANCE.getEnableSaveDeletedMessages().Bool() || NaConfig.INSTANCE.getEnableSaveEditsHistory().Bool())) {
                String fileName = f.getName();
                if (!TextUtils.isEmpty(fileName)) {
                    File found = AyuMessageUtils.findExistingFileByBaseNameFast(fileName);
                    if (found == null || !found.exists()) {
                        fileName = "ttl_" + messageObject.getDialogId() + "_" + messageObject.getId() + "_" + fileName;
                        found = AyuMessageUtils.findExistingFileByBaseNameFast(fileName);
                    }
                    if (found != null && found.exists()) {
                        path = found.getAbsolutePath();
                    }
                }
            }
        }
        if (TextUtils.isEmpty(path)) {
            File f = FileLoader.getInstance(accountId).getPathToAttach(messageObject.getDocument(), true);
            if (f.exists() && !f.getAbsolutePath().endsWith("/cache")) {
                path = f.getAbsolutePath();
            } else {
                f = FileLoader.getInstance(accountId).getPathToAttach(messageObject.getDocument());
                if (f.exists()) {
                    path = f.getAbsolutePath();
                }
            }
        }
        return path != null && !path.endsWith("/cache") ? path : null;
    }

    public static void addMessageToClipboard(MessageObject selectedObject, Runnable callback) {
        String path = getPathToMessage(selectedObject);
        if (!TextUtils.isEmpty(path)) {
            File file = new File(path);
            if (file.exists()) {
                addFileToClipboard(file, callback);
            }
        }
    }

    public static void addMessageToClipboardAsSticker(MessageObject selectedObject, Runnable callback) {
        String path = getPathToMessage(selectedObject);
        try {
            if (!TextUtils.isEmpty(path)) {
                Bitmap image = BitmapFactory.decodeFile(path);
                if (image != null) {
                    File file2 = path.endsWith(".jpg") ? new File(path.replace(".jpg", ".webp")) : new File(path + ".webp");
                    try (FileOutputStream stream = new FileOutputStream(file2)) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            image.compress(Bitmap.CompressFormat.WEBP_LOSSLESS, 100, stream);
                        } else {
                            image.compress(Bitmap.CompressFormat.WEBP, 100, stream);
                        }
                    } finally {
                        image.recycle();
                    }
                    addFileToClipboard(file2, callback);
                }
            }
        } catch (Exception ignored) {
        }
    }

    public static void addFileToClipboard(File file, Runnable callback) {
        try {
            Context context = ApplicationLoader.applicationContext;
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            Uri uri = FileProvider.getUriForFile(context, ApplicationLoader.getApplicationId() + ".provider", file);
            ClipData clip = ClipData.newUri(context.getContentResolver(), "label", uri);
            clipboard.setPrimaryClip(clip);
            if (callback != null) callback.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }
}
