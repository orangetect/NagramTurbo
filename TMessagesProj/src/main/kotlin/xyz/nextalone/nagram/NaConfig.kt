package xyz.nextalone.nagram

import android.content.SharedPreferences
import android.net.Uri
import android.util.Base64
import org.telegram.messenger.LocaleController
import org.telegram.messenger.R
import org.telegram.messenger.UserConfig
import tw.nekomimi.nekogram.config.ConfigItem
import xyz.nextalone.nagram.helper.AvatarCornersHelper
import xyz.nextalone.nagram.helper.DoubleTap
import tw.nekomimi.nekogram.config.ConfigItemKeyLinked
import java.io.ByteArrayInputStream
import java.io.ObjectInputStream
import androidx.core.net.toUri


object NaConfig {
    const val TAG =
        "NextAlone"
    val preferences: SharedPreferences =
        NkmrConfig.preferences
    val sync =
        Any()
    private var configLoaded =
        false
    private val configs =
        ArrayList<ConfigItem>()

    // Configs
    val forceCopy =
        addConfig(
            "ForceCopy",
            ConfigItem.configTypeBool,
            false
        )
    val disableSecondAddress =
        addConfig(
            "disableSecondAddress",
            ConfigItem.configTypeBool,
            true
        )
    val showInvertReply =
        addConfig(
            "InvertReply",
            ConfigItem.configTypeBool,
            false
        )
    val showGreatOrPoor =
        addConfig(
            "GreatOrPoor",
            ConfigItem.configTypeBool,
            false
        )
    val showTextBold =
        addConfig(
            "TextBold",
            ConfigItem.configTypeBool,
            true
        )
    val showTextItalic =
        addConfig(
            "TextItalic",
            ConfigItem.configTypeBool,
            true
        )
    val showTextMono =
        addConfig(
            "TextMonospace",
            ConfigItem.configTypeBool,
            true
        )
    val showTextStrikethrough =
        addConfig(
            "TextStrikethrough",
            ConfigItem.configTypeBool,
            true
        )
    val showTextUnderline =
        addConfig(
            "TextUnderline",
            ConfigItem.configTypeBool,
            true
        )
    val showTextQuote =
        addConfig(
            "TextQuote",
            ConfigItem.configTypeBool,
            true
        )
    val showTextSpoiler =
        addConfig(
            "TextSpoiler",
            ConfigItem.configTypeBool,
            true
        )
    val showTextCreateLink =
        addConfig(
            "TextLink",
            ConfigItem.configTypeBool,
            true
        )
    val showTextCreateMention =
        addConfig(
            "TextCreateMention",
            ConfigItem.configTypeBool,
            true
        )
    val showTextRegular =
        addConfig(
            "TextRegular",
            ConfigItem.configTypeBool,
            true
        )
    val combineMessage =
        addConfig(
            "CombineMessage",
            ConfigItem.configTypeInt,
            0
        )
    val showTextUndoRedo =
        addConfig(
            "TextUndoRedo",
            ConfigItem.configTypeBool,
            false
        )
    val noiseSuppressAndVoiceEnhance =
        addConfig(
            "NoiseSuppressAndVoiceEnhance",
            ConfigItem.configTypeBool,
            false
        )
    val showNoQuoteForward =
        addConfig(
            "NoQuoteForward",
            ConfigItem.configTypeBool,
            true
        )
    val showRepeatAsCopy =
        addConfig(
            "RepeatAsCopy",
            ConfigItem.configTypeBool,
            false
        )
    val doubleTapActionIncoming =
        addConfig(
            "DoubleTapActionIncoming",
            ConfigItem.configTypeInt,
            0
        )
    val doubleTapActionOutgoing =
        addConfig(
            "DoubleTapActionOutgoing",
            ConfigItem.configTypeInt,
            0
        )
    val showCopyPhoto =
        addConfig(
            "CopyPhoto",
            ConfigItem.configTypeBool,
            false
        )
    val showReactions =
        addConfig(
            "Reactions",
            ConfigItem.configTypeBool,
            true
        )
    val showServicesTime =
        addConfig(
            "ShowServicesTime",
            ConfigItem.configTypeBool,
            true
        )
    val customTitle =
        addConfig(
            "CustomTitle",
            ConfigItem.configTypeString,
            LocaleController.getString(
                R.string.NekoX
            )
        )
    val useSystemUnlock =
        addConfig(
            "UseSystemUnlock",
            ConfigItem.configTypeBool,
            true
        )
    val codeSyntaxHighlight =
        addConfig(
            "CodeSyntaxHighlight",
            ConfigItem.configTypeBool,
            true
        )
    val dateOfForwardedMsg =
        addConfig(
            "DateOfForwardedMsg",
            ConfigItem.configTypeBool,
            false
        )
    val showForwardCount =
        addConfig(
            "ShowForwardCount",
            ConfigItem.configTypeBool,
            true
        )
    val showMessageID =
        addConfig(
            "ShowMessageID",
            ConfigItem.configTypeBool,
            false
        )
    val showRPCError =
        addConfig(
            "ShowRPCError",
            ConfigItem.configTypeBool,
            false
        )
    val showPremiumStarInChat =
        addConfig(
            "ShowPremiumStarInChat",
            ConfigItem.configTypeBool,
            true
        )
    val showPremiumAvatarAnimation =
        addConfig(
            "ShowPremiumAvatarAnimation",
            ConfigItem.configTypeBool,
            true
        )
    val alwaysSaveChatOffset =
        addConfig(
            "AlwaysSaveChatOffset",
            ConfigItem.configTypeBool,
            true
        )
    val autoReplaceRepeat =
        addConfig(
            "AutoReplaceRepeat",
            ConfigItem.configTypeBool,
            true
        )
    val autoInsertGIFCaption =
        addConfig(
            "AutoInsertGIFCaption",
            ConfigItem.configTypeBool,
            true
        )
    val defaultMonoLanguage =
        addConfig(
            "DefaultMonoLanguage",
            ConfigItem.configTypeString,
            ""
        )
    val disableGlobalSearch =
        addConfig(
            "DisableGlobalSearch",
            ConfigItem.configTypeBool,
            false
        )
    val hideOriginAfterTranslation: ConfigItem =
        addConfig(
            "HideOriginAfterTranslation",
            ConfigItem.configTypeBool,
            false
        )
    val zalgoFilter =
        addConfig(
            "ZalgoFilter",
            ConfigItem.configTypeBool,
            false
        )
    val customChannelLabel =
        addConfig(
            "CustomChannelLabel",
            ConfigItem.configTypeString,
            LocaleController.getString(
                R.string.channelLabel
            )
        )
    val alwaysShowDownloadIcon =
        addConfig(
            "AlwaysShowDownloadIcon",
            ConfigItem.configTypeBool,
            false
        )
    val quickToggleAnonymous =
        addConfig(
            "QuickToggleAnonymous",
            ConfigItem.configTypeBool,
            false
        )
    val realHideTimeForSticker =
        addConfig(
            "RealHideTimeForSticker",
            ConfigItem.configTypeBool,
            false
        )
    val ignoreFolderCount =
        addConfig(
            "IgnoreFolderCount",
            ConfigItem.configTypeBool,
            false
        )
    val customArtworkApi =
        addConfig(
            "CustomArtworkApi",
            ConfigItem.configTypeString,
            ""
        )
    val customGreat =
        addConfig(
            "CustomGreat",
            ConfigItem.configTypeString,
            LocaleController.getString(
                R.string.Great
            )
        )
    val CustomPoor =
        addConfig(
            "CustomPoor",
            ConfigItem.configTypeString,
            LocaleController.getString(
                R.string.Poor
            )

        )
    val customEditedMessage =
        addConfig(
            "CustomEditedMessage",
            ConfigItem.configTypeString,
            ""
        )
    val showEditedIcon =
        addConfig(
            "ShowEditedIcon",
            ConfigItem.configTypeBool,
            false
        )
    val disableProxyWhenVpnEnabled =
        addConfig(
            "DisableProxyWhenVpnEnabled",
            ConfigItem.configTypeBool,
            false
        )
    val fakeHighPerformanceDevice =
        addConfig(
            "FakeHighPerformanceDevice",
            ConfigItem.configTypeBool,
            false
        )
    val disableEmojiDrawLimit =
        addConfig(
            "DisableEmojiDrawLimit",
            ConfigItem.configTypeBool,
            false
        )
    val iconDecoration =
        addConfig(
            "IconDecoration",
            ConfigItem.configTypeInt,
            0
        )
    val notificationIcon =
        addConfig(
            "NotificationIcon",
            ConfigItem.configTypeInt,
            1
        )
    val showSetReminder =
        addConfig(
            "SetReminder",
            ConfigItem.configTypeBool,
            false
        )
    val showOnlineStatus =
        addConfig(
            "ShowOnlineStatus",
            ConfigItem.configTypeBool,
            false
        )
    val showFullAbout =
        addConfig(
            "ShowFullAbout",
            ConfigItem.configTypeBool,
            false
        )
    val hideMessageSeenTooltip =
        addConfig(
            "HideMessageSeenTooltip",
            ConfigItem.configTypeBool,
            false
        )
    val autoTranslate =
        addConfig(
            "AutoTranslate",
            ConfigItem.configTypeBool,
            false
        )
    val typeMessageHintUseGroupName =
        addConfig(
            "TypeMessageHintUseGroupName",
            ConfigItem.configTypeBool,
            false
        )
    val showSendAsUnderMessageHint =
        addConfig(
            "ShowSendAsUnderMessageHint",
            ConfigItem.configTypeBool,
            false
        )
    val hideBotButtonInInputField =
        addConfig(
            "HideBotButtonInInputField",
            ConfigItem.configTypeBool,
            false
        )
    val chatDecoration =
        addConfig(
            "ChatDecoration",
            ConfigItem.configTypeInt,
            0
        )
    val doNotUnarchiveBySwipe =
        addConfig(
            "DoNotUnarchiveBySwipe",
            ConfigItem.configTypeBool,
            false
        )
    val doNotShareMyPhoneNumber =
        addConfig(
            "DoNotShareMyPhoneNumber",
            ConfigItem.configTypeBool,
            false
        )
    val defaultDeleteMenu =
        addConfig(
            "DefaultDeleteMenu",
            ConfigItem.configTypeInt,
            0
        )
    val defaultDeleteMenuBanUsers =
        addConfig(
            "DeleteBanUsers",
            defaultDeleteMenu,
            3,
            false
        )
    val defaultDeleteMenReportSpam =
        addConfig(
            "DeleteReportSpam",
            defaultDeleteMenu,
            2,
            false
        )
    val defaultDeleteMenuDeleteAll =
        addConfig(
            "DeleteAll",
            defaultDeleteMenu,
            1,
            false
        )
    val defaultDeleteMenuDoActionsInCommonGroups =
        addConfig(
            "DoActionsInCommonGroups",
            defaultDeleteMenu,
            0,
            false
        )
    val defaultDeleteMenuDeleteAllReactions =
        addConfig(
            "DeleteAllReactionsFromUsers",
            defaultDeleteMenu,
            4,
            false
        )
    val disableSuggestionView =
        addConfig(
            "DisableSuggestionView",
            ConfigItem.configTypeBool,
            false
        )
    val disableStories =
        addConfig(
            "DisableStories",
            ConfigItem.configTypeBool,
            false
        )
    val disableSendReadStories =
        addConfig(
            "DisableSendReadStories",
            ConfigItem.configTypeBool,
            false
        )
    val hideFilterMuteAll =
        addConfig(
            "HideFilterMuteAll",
            ConfigItem.configTypeBool,
            false
        )
    val useLocalQuoteColor =
        addConfig(
            "UseLocalQuoteColor",
            ConfigItem.configTypeBool,
            false
        )
    val useLocalQuoteColorData =
        addConfig(
            "useLocalQuoteColorData",
            ConfigItem.configTypeString,
            ""
        )
    val showRecentOnlineStatus =
        addConfig(
            "ShowRecentOnlineStatus",
            ConfigItem.configTypeBool,
            false
        )
    val avatarCorners =
        addConfig(
            "AvatarCorners",
            ConfigItem.configTypeInt,
            AvatarCornersHelper.DEFAULT_PERCENT
        )
    val disableCustomWallpaperUser =
        addConfig(
            "DisableCustomWallpaperUser",
            ConfigItem.configTypeBool,
            false
        )
    val disableCustomWallpaperChannel =
        addConfig(
            "DisableCustomWallpaperChannel",
            ConfigItem.configTypeBool,
            false
        )
    val externalStickerCache =
        addConfig(
            "ExternalStickerCache",
            ConfigItem.configTypeString,
            ""
        )
    var externalStickerCacheUri: Uri?
        get() = externalStickerCache.String().let { if (it.isBlank()) return null else return it.toUri() }
        set(value) = externalStickerCache.setConfigString(value.toString())
    val externalStickerCacheAutoRefresh =
        addConfig(
            "ExternalStickerCacheAutoRefresh",
            ConfigItem.configTypeBool,
            false
        )
    val externalStickerCacheDirNameType =
        addConfig(
            "ExternalStickerCacheDirNameType",
            ConfigItem.configTypeInt,
            0
        )
    val disableMarkdown =
        addConfig(
            "DisableMarkdown",
            ConfigItem.configTypeBool,
            false
        )
    val newMarkdownParser =
        addConfig(
            "NewMarkdownParser",
            ConfigItem.configTypeBool,
            true
        )
    val markdownParseLinks =
        addConfig(
            "MarkdownParseLinks",
            ConfigItem.configTypeBool,
            true
        )
    val disableClickProfileGalleryView =
        addConfig(
            "DisableClickProfileGalleryView",
            ConfigItem.configTypeBool,
            false
        )
    val showSmallGIF =
        addConfig(
            "ShowSmallGIF",
            ConfigItem.configTypeBool,
            false
        )
    val disableClickCommandToSend =
        addConfig(
            "DisableClickCommandToSend",
            ConfigItem.configTypeBool,
            false
        )
    val disableDialogsFloatingButton =
        addConfig(
            "DisableDialogsFloatingButton",
            ConfigItem.configTypeBool,
            false
        )
    val disableFlagSecure =
        addConfig(
            "DisableFlagSecure",
            ConfigItem.configTypeBool,
            false
        )
    val showQuickReplyInBotCommands =
        addConfig(
            "ShowQuickReplyInBotCommands",
            ConfigItem.configTypeBool,
            false
        )
    val pushServiceType =
        addConfig(
            "PushServiceType",
            ConfigItem.configTypeInt,
            1
        )
    val pushServiceTypeInAppDialog =
        addConfig(
            "PushServiceTypeInAppDialog",
            ConfigItem.configTypeBool,
            true
        )
    val pushServiceTypeUnifiedGateway =
        addConfig(
            "PushServiceTypeUnifiedGateway",
            ConfigItem.configTypeString,
            "https://p2p.hoyolab.pp.ua/"
        )
    val pushServiceTypeUnifiedSimple =
        addConfig(
            "PushServiceTypeUnifiedSimple",
            ConfigItem.configTypeString,
            ""
        )
    val pushServiceTypeUnifiedWebPushPrivateKey =
        addConfig(
            "PushServiceTypeUnifiedWebPushPrivateKey",
            ConfigItem.configTypeString,
            ""
        )
    val pushServiceTypeUnifiedWebPushPublicKey =
        addConfig(
            "PushServiceTypeUnifiedWebPushPublicKey",
            ConfigItem.configTypeString,
            ""
        )
    val pushServiceTypeUnifiedWebPushAuthSecret =
        addConfig(
            "PushServiceTypeUnifiedWebPushAuthSecret",
            ConfigItem.configTypeString,
            ""
        )
    val sendMp4DocumentAsVideo =
        addConfig(
            "SendMp4DocumentAsVideo",
            ConfigItem.configTypeBool,
            false
        )
    val channelBottomButton =
        addConfig(
            "ChannelBottomButton",
            ConfigItem.configTypeInt,
            ChannelBottomButton.MUTE.value
        )
    val hideChannelGiftButton =
        addConfig(
            "HideChannelGiftButton",
            ConfigItem.configTypeBool,
            false
        )
    val ignoreBlockedReplies =
        addConfig(
            "IgnoreBlockedReplies",
            ConfigItem.configTypeBool,
            false
        )
    val disablePreviewVideoSoundShortcut =
        addConfig(
            "DisablePreviewVideoSoundShortcut",
            ConfigItem.configTypeBool,
            false
        )
    val disableAutoWebLogin =
        addConfig(
            "DisableAutoWebLogin",
            ConfigItem.configTypeBool,
            false
        )
    val sentryAnalytics =
        addConfig(
            "SentryAnalytics",
            ConfigItem.configTypeBool,
            true
        )
    val regexFiltersEnabled =
        addConfig(
            "RegexFilters",
            ConfigItem.configTypeBool,
            false
        )
    val regexFiltersData =
        addConfig(
            "RegexFiltersData",
            ConfigItem.configTypeString,
            "[]"
        )

    // Step 2: ported from NagramX — keys used by AyuGram / regex filters /
    // bookmarks / pinned reactions / translator-mode. Verbatim key, type, default.
    val enableSaveDeletedMessages =
        addConfig(
            "EnableSaveDeletedMessages",
            ConfigItem.configTypeBool,
            false
        )
    val enableSaveEditsHistory =
        addConfig(
            "EnableSaveEditsHistory",
            ConfigItem.configTypeBool,
            false
        )
    val saveLocalLastSeen =
        addConfig(
            "SaveLocalLastSeen",
            ConfigItem.configTypeBool,
            false
        )
    val messageSavingSaveMedia =
        addConfig(
            "MessageSavingSaveMedia",
            ConfigItem.configTypeBool,
            true
        )
    val saveMediaInPrivateChats =
        addConfig(
            "SaveMediaInPrivateChats",
            ConfigItem.configTypeBool,
            true
        )
    val saveMediaInPrivateChannels =
        addConfig(
            "SaveMediaInPrivateChannels",
            ConfigItem.configTypeBool,
            true
        )
    val saveMediaInPrivateGroups =
        addConfig(
            "SaveMediaInPrivateGroups",
            ConfigItem.configTypeBool,
            true
        )
    val saveMediaInPublicChannels =
        addConfig(
            "SaveMediaInPublicChannels",
            ConfigItem.configTypeBool,
            true
        )
    val saveMediaInPublicGroups =
        addConfig(
            "SaveMediaInPublicGroups",
            ConfigItem.configTypeBool,
            true
        )
    val saveDeletedMessageForBot =
        addConfig(
            "SaveDeletedMessageForBot", // save in bot chats
            ConfigItem.configTypeBool,
            false
        )
    val saveDeletedMessageForBotUser =
        addConfig(
            "SaveDeletedMessageForBotUser", // all messages from bot
            ConfigItem.configTypeBool,
            false
        )
    val translucentDeletedMessages =
        addConfig(
            "TranslucentDeletedMessages",
            ConfigItem.configTypeBool,
            true
        )
    val useDeletedIcon =
        addConfig(
            "UseDeletedIcon",
            ConfigItem.configTypeBool,
            true
        )
    val useEditedIcon =
        addConfig(
            "UseEditedIcon",
            ConfigItem.configTypeBool,
            true
        )
    val customDeletedMark =
        addConfig(
            "CustomDeletedMark",
            ConfigItem.configTypeString,
            ""
        )
    val blockedChannelsData =
        addConfig(
            "BlockedChannelsData",
            ConfigItem.configTypeString,
            "[]"
        )
    val customFilteredUsersData =
        addConfig(
            "CustomFilteredUsersData",
            ConfigItem.configTypeString,
            "[]"
        )
    val regexChatFiltersData =
        addConfig(
            "RegexChatFiltersData",
            ConfigItem.configTypeString,
            "[]"
        )
    val regexFiltersExcludedDialogs =
        addConfig(
            "RegexFiltersExcludedDialogs",
            ConfigItem.configTypeString,
            "[]"
        )
    val disableCrashlyticsCollection =
        addConfig(
            "DisableCrashlyticsCollection",
            ConfigItem.configTypeBool,
            false
        )
    val iconReplacements =
        addConfig(
            "IconReplacements",
            ConfigItem.configTypeInt,
            0
        )
    val pinnedReactionsChannels =
        addConfig(
            "PinnedReactionsChannels",
            ConfigItem.configTypeString,
            "[]"
        )
    val pinnedReactionsChats =
        addConfig(
            "PinnedReactionsChats",
            ConfigItem.configTypeString,
            "[]"
        )
    val usePinnedReactionsChannels =
        addConfig(
            "UsePinnedReactionsChannels",
            ConfigItem.configTypeBool,
            false
        )
    val usePinnedReactionsChats =
        addConfig(
            "UsePinnedReactionsChats",
            ConfigItem.configTypeBool,
            false
        )
    val translatorMode =
        addConfig(
            "TranslatorMode",
            ConfigItem.configTypeInt,
            0 // 0: off; 1: manual only; 2: all
        )
    val showAddToBookmark =
        addConfig(
            "ShowAddToBookmark",
            ConfigItem.configTypeBool,
            false
        )
    val googleTranslateExp =
        addConfig(
            "GoogleTranslateExp",
            ConfigItem.configTypeBool,
            true
        )
    val regexFiltersEnableInChats =
        addConfig(
            "RegexFiltersEnableInChats",
            ConfigItem.configTypeBool,
            true
        )
    val showTimeHint =
        addConfig(
            "ShowTimeHint",
            ConfigItem.configTypeBool,
            true
        )
    val showHiddenFeature =
        addConfig(
            "ShowHiddenFeature",
            ConfigItem.configTypeBool,
            false
        )
    val searchHashtagDefaultPageChannel =
        addConfig(
            "SearchHashtagDefaultPageChannel",
            ConfigItem.configTypeInt,
            0
        )
    val searchHashtagDefaultPageChat =
        addConfig(
            "SearchHashtagDefaultPageChat",
            ConfigItem.configTypeInt,
            0
        )
    val openUrlOutBotWebViewRegex =
        addConfig(
            "OpenUrlOutBotWebViewRegex",
            ConfigItem.configTypeString,
            ""
        )
    val enablePanguOnSending =
        addConfig(
            "EnablePanguOnSending",
            ConfigItem.configTypeBool,
            false
        )
    val enablePanguOnEditing =
        addConfig(
            "EnablePanguOnEditing",
            ConfigItem.configTypeBool,
            false
        )
    val enablePanguOnReceiving =
        addConfig(
            "EnablePanguOnReceiving",
            ConfigItem.configTypeBool,
            false
        )
    val defaultHlsVideoQuality =
        addConfig(
            "DefaultHlsVideoQuality",
            ConfigItem.configTypeInt,
            0
        )
    val disableBotOpenButton =
        addConfig(
            "DisableBotOpenButton",
            ConfigItem.configTypeBool,
            false
        )
    val customTitleUserName =
        addConfig(
            "CustomTitleUserName",
            ConfigItem.configTypeBool,
            false
        )
    val enhancedVideoBitrate =
        addConfig(
            "EnhancedVideoBitrate",
            ConfigItem.configTypeBool,
            false
        )
    private val disableTrendingFlags =
        addConfig(
            "DisableTrendingFlags",
            ConfigItem.configTypeInt,
            0
        )
    val disableStarsSubscription =
        addConfig(
            "DisableStarsSubscription",
            disableTrendingFlags,
            0,
            false
        )
    val disablePremiumExpiring =
        addConfig(
            "DisablePremiumExpiring",
            disableTrendingFlags,
            1,
            false
        )
    val disablePremiumUpgrade =
        addConfig(
            "DisablePremiumUpgrade",
            disableTrendingFlags,
            2,
            false
        )
    val disablePremiumChristmas =
        addConfig(
            "DisablePremiumChristmas",
            disableTrendingFlags,
            3,
            false
        )
    val disableBirthdayContact =
        addConfig(
            "DisableBirthdayContact",
            disableTrendingFlags,
            4,
            false
        )
    val disablePremiumRestore =
        addConfig(
            "DisablePremiumRestore",
            disableTrendingFlags,
            5,
            false
        )
    val disableFeatuerdEmojis =
        addConfig(
            "DisableFeatuerdEmojis",
            disableTrendingFlags,
            6,
            false
        )
    val disableFeaturedStickers =
        addConfig(
            "DisableFeaturedStickers",
            disableTrendingFlags,
            7,
            false
        )
    val disableFeaturedGifs =
        addConfig(
            "DisableFeaturedGifs",
            disableTrendingFlags,
            8,
            false
        )
    val disablePremiumFavoriteEmojiTags =
        addConfig(
            "DisablePremiumFavoriteEmojiTags",
            disableTrendingFlags,
            9,
            false
        )
    val disableFavoriteSearchEmojiTags =
        addConfig(
            "DisableFavoriteSearchEmojiTags",
            disableTrendingFlags,
            10,
            false
        )
    val disableNonPremiumChannelChatShow =
        addConfig(
            "DisableNonPremiumChannelChatShow",
            disableTrendingFlags,
            11,
            false
        )
    val disableShortcutTagActions =
        addConfig(
            "DisableShortcutTagActions",
            disableTrendingFlags,
            12,
            false
        )
    val disablePhoneSharePrompt =
        addConfig(
            "DisablePhoneSharePrompt",
            disableTrendingFlags,
            13,
            false
        )
    val disablePremiumSendTodo =
        addConfig(
            "DisablePremiumSendTodo",
            disableTrendingFlags,
            14,
            false
        )
    val disableEmptyStarButton =
        addConfig(
            "DisableEmptyStarButton",
            disableTrendingFlags,
            15,
            false
        )
    val disableGifts =
        addConfig(
            "DisableGifts",
            disableTrendingFlags,
            16,
            false
    )
    val disableRepeatInChannel =
        addConfig(
            "DisableRepeatInChannel",
            ConfigItem.configTypeBool,
            false
        )
    val hideChannelStarsReaction =
        addConfig(
            "HideChannelStarsReaction",
            ConfigItem.configTypeBool,
            false
        )
    val confirmStarsReaction =
        addConfig(
            "ConfirmStarsReaction",
            ConfigItem.configTypeBool,
            false
        )

    @JvmStatic
    fun isRealPremium(currentAccount: Int): Boolean {
        val user = UserConfig.getInstance(currentAccount).currentUser
        return user != null && user.premium
    }

    @JvmStatic
    fun shouldHideChannelStarsReaction(currentAccount: Int): Boolean {
        return isRealPremium(currentAccount) && hideChannelStarsReaction.Bool()
    }

    @JvmStatic
    fun shouldConfirmStarsReaction(currentAccount: Int): Boolean {
        return isRealPremium(currentAccount) && confirmStarsReaction.Bool()
    }
    val disableActionBarButton =
        addConfig(
            "DisableActionBarButton",
            ConfigItem.configTypeInt,
            0
        )
    val disableActionBarButtonReply =
        addConfig(
            "Reply",
            disableActionBarButton,
            0,
            false
        )
    val disableActionBarButtonEdit =
        addConfig(
            "Edit",
            disableActionBarButton,
            1,
            false
        )
    val disableActionBarButtonSelectBetween =
        addConfig(
            "SelectBetween",
            disableActionBarButton,
            2,
            false
        )
    val disableActionBarButtonCopy =
        addConfig(
            "Copy",
            disableActionBarButton,
            3,
            false
        )
    val disableActionBarButtonForward =
        addConfig(
            "Forward",
            disableActionBarButton,
            4,
            false
        )
    val coloredAdminTitle =
        addConfig(
            "ColoredAdminTitle",
            ConfigItem.configTypeBool,
            false
        )
    val playerDecoder =
        addConfig(
            "PlayerDecoder",
            ConfigItem.configTypeInt,
            2
        )
    val showUserIconsInChatsList =
        addConfig(
            "ShowUserIconsInChatsList",
            ConfigItem.configTypeBool,
            false
        )
    val removeFavouriteStickersInRecentStickers =
        addConfig(
            "RemoveFavouriteStickersInRecentStickers",
            ConfigItem.configTypeBool,
            true
        )
    val showVoteCountBeforeVote =
        addConfig(
            "ShowVoteCountBeforeVote",
            ConfigItem.configTypeBool,
            false
        )
    val hideInstantCamera =
        addConfig(
            "HideInstantCamera",
            ConfigItem.configTypeBool,
            false
        )
    val useSystemAiService =
        addConfig(
            "UseSystemAiService",
            ConfigItem.configTypeBool,
            true
        )
    val navigationAnimationSpring =
        addConfig(
            "NavigationAnimationSpring",
            ConfigItem.configTypeBool,
            true
        )
    val useSystemPhotoPicker =
        addConfig(
            "UseSystemPhotoPicker",
            ConfigItem.configTypeBool,
            false
        )
    var tabStyle =
        addConfig(
            "TabStyle",
            ConfigItem.configTypeInt,
            0
        )
    val chatActivityNavbarTransparent =
        addConfig(
            "ChatActivityNavbarTransparent",
            ConfigItem.configTypeBool,
            false
        )
    val fixUrlPagePreview =
        addConfig(
            "FixUrlPagePreview",
            ConfigItem.configTypeBool,
            true
        )
    val fixUrlAutoInlineBot =
        addConfig(
            "FixUrlAutoInlineBot",
            ConfigItem.configTypeBool,
            true
        )
    val localInlineBotRulesData =
        addConfig(
            "LocalInlineBotRulesData",
            ConfigItem.configTypeString,
            ""
        )
    val localInlineBotRulesEnabled =
        addConfig(
            "LocalInlineBotRulesEnabled",
            ConfigItem.configTypeString,
            ""
        )
    val disabledRemoteInlineBotRules =
        addConfig(
            "DisabledRemoteInlineBotRules",
            ConfigItem.configTypeString,
            ""
        )
    val fixUrlAutoInlineBotSkipMediaPreview =
        addConfig(
            "FixUrlAutoInlineBotSkipMediaPreview",
            ConfigItem.configTypeBool,
            false
        )
    val deepLxCustomApi =
        addConfig(
            "DeepLxCustomApi",
            ConfigItem.configTypeString,
            ""
        )
    val deepLFormality =
        addConfig(
            "DeepLFormality",
            ConfigItem.configTypeInt,
            0 // 0: default, 1: more formal, 2: less formal
        )
    val deepLApiKey =
        addConfig(
            "DeepLApiKey",
            ConfigItem.configTypeString,
            ""
        )
    val deepLFreeApiKey =
        addConfig(
            "DeepLFreeApiKey",
            ConfigItem.configTypeString,
            ""
        )
    val summarizeTextButton =
        addConfig(
            "SummarizeTextButton",
            ConfigItem.configTypeInt,
            0
        )
    val disablePredictiveBackAnimation =
        addConfig(
            "DisablePredictiveBackAnimation",
            ConfigItem.configTypeBool,
            false
        )

    // Step 2: ported from NagramX — per-provider LLM keys used by the ported
    // llm/* layer (LlmConfig / PresetRegistry). N keeps its own single-key
    // LLM model (llmProvider / llmApiKeys) alongside; the two do not share keys.
    val llmProviderPreset =
        addConfig(
            "LlmProviderPreset",
            ConfigItem.configTypeInt,
            0
        )
    val llmProviderOpenAIKey =
        addConfig(
            "LlmProviderOpenAIKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderOpenAIModel =
        addConfig(
            "LlmProviderOpenAIModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderGeminiKey =
        addConfig(
            "LlmProviderGeminiKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderGeminiModel =
        addConfig(
            "LlmProviderGeminiModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderGroqKey =
        addConfig(
            "LlmProviderGroqKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderGroqModel =
        addConfig(
            "LlmProviderGroqModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderDeepSeekKey =
        addConfig(
            "LlmProviderDeepSeekKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderDeepSeekModel =
        addConfig(
            "LlmProviderDeepSeekModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderXAIKey =
        addConfig(
            "LlmProviderXAIKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderXAIModel =
        addConfig(
            "LlmProviderXAIModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderCerebrasKey =
        addConfig(
            "LlmProviderCerebrasKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderCerebrasModel =
        addConfig(
            "LlmProviderCerebrasModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderOllamaCloudKey =
        addConfig(
            "LlmProviderOllamaCloudKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderOllamaCloudModel =
        addConfig(
            "LlmProviderOllamaCloudModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderOpenRouterKey =
        addConfig(
            "LlmProviderOpenRouterKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderOpenRouterModel =
        addConfig(
            "LlmProviderOpenRouterModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderVercelAIGatewayKey =
        addConfig(
            "LlmProviderVercelAIGatewayKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderVercelAIGatewayModel =
        addConfig(
            "LlmProviderVercelAIGatewayModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderVertexKey =
        addConfig(
            "LlmProviderVertexKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmProviderVertexModel =
        addConfig(
            "LlmProviderVertexModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmApiKey =
        addConfig(
            "LlmApiKey",
            ConfigItem.configTypeString,
            ""
        )
    val llmModelName =
        addConfig(
            "LlmModelName",
            ConfigItem.configTypeString,
            ""
        )
    val llmProvider =
        addConfig(
            "LLMProvider",
            ConfigItem.configTypeInt,
            0
        )
    val llmApiFormat =
        addConfig(
            "LLMApiFormat",
            ConfigItem.configTypeInt,
            0
        )
    val llmApiKeys =
        addConfig(
            "LLMApiKeys",
            ConfigItem.configTypeString,
            ""
        )
    val llmApiUrl =
        addConfig(
            "LLMApiUrl",
            ConfigItem.configTypeString,
            "https://api.openai.com/v1/chat/completions"
        )
    val llmOpenAIModel =
        addConfig(
            "LLMOpenAIModel",
            ConfigItem.configTypeString,
            "gpt-4.1-mini"
        )
    val llmGeminiModel =
        addConfig(
            "LLMGeminiModel",
            ConfigItem.configTypeString,
            "gemini-2.5-flash"
        )
    val llmGroqModel =
        addConfig(
            "LLMGroqModel",
            ConfigItem.configTypeString,
            "llama-3.3-70b-versatile"
        )
    val llmDeepSeekModel =
        addConfig(
            "LLMDeepSeekModel",
            ConfigItem.configTypeString,
            "deepseek-chat"
        )
    val llmXAIModel =
        addConfig(
            "LLMXAIModel",
            ConfigItem.configTypeString,
            "grok-3-mini-fast"
        )
    val llmZhipuAIModel =
        addConfig(
            "LLMZhipuAIModel",
            ConfigItem.configTypeString,
            "GLM-4-Flash"
        )
    val llmMistralModel =
        addConfig(
            "LLMMistralModel",
            ConfigItem.configTypeString,
            "mistral-small-latest"
        )
    val llmOpenRouterModel =
        addConfig(
            "LLMOpenRouterModel",
            ConfigItem.configTypeString,
            "meta-llama/llama-3.3-70b-instruct"
        )
    val llmQwenModel =
        addConfig(
            "LLMQwenModel",
            ConfigItem.configTypeString,
            "qwen-turbo-latest"
        )
    val llmMoonshotModel =
        addConfig(
            "LLMMoonshotModel",
            ConfigItem.configTypeString,
            "moonshot-v1-8k"
        )
    val llmSiliconFlowModel =
        addConfig(
            "LLMSiliconFlowModel",
            ConfigItem.configTypeString,
            "Qwen/Qwen2.5-7B-Instruct"
        )
    val llmCustomModel =
        addConfig(
            "LLMCustomModel",
            ConfigItem.configTypeString,
            ""
        )
    val llmSystemPrompt =
        addConfig(
            "LLMSystemPrompt",
            ConfigItem.configTypeString,
            ""
        )
    val llmTranslationPrompt =
        addConfig(
            "LLMTranslationPrompt",
            ConfigItem.configTypeString,
            ""
        )
    val llmUseContext =
        addConfig(
            "LLMUseContext",
            ConfigItem.configTypeBool,
            false
        )
    val llmTemperature =
        addConfig(
            "LLMTemperature",
            ConfigItem.configTypeString,
            "0.7"
        )
    val mainTabsStyle =
        addConfig(
            "MainTabsStyle",
            ConfigItem.configTypeInt,
            0
        )
    val hideTabBarPermissionWarnings =
        addConfig(
            "HideTabBarPermissionWarnings",
            ConfigItem.configTypeBool,
            false
        )
    val showRecentChatsOnTabLongPress =
        addConfig(
            "ShowRecentChatsOnTabLongPress",
            ConfigItem.configTypeBool,
            false
        )
    val customIpStrategy =
        addConfig(
            "CustomIpStrategy",
            ConfigItem.configTypeInt,
            0
        )
    val customDialogsMenu =
        addConfig(
            "CustomDialogsMenu",
            ConfigItem.configTypeInt,
            59
        )
    val customDialogsMenuTheme =
        addConfig(
            "SwitchThemeToDay",
            customDialogsMenu,
            0,
            true
        )
    val showRecentChatsInSidebar =
        addConfig(
            "ShowRecentChatsInSidebar",
            ConfigItem.configTypeBool,
            true
        )
    val customDialogsMenuNewGroup =
        addConfig(
            "NewGroup",
            customDialogsMenu,
            1,
            true
        )
    val customDialogsMenuNewMessage =
        addConfig(
            "NewMessageTitle",
            customDialogsMenu,
            2,
            false
        )
    val customDialogsMenuSavedMessages =
        addConfig(
            "SavedMessages",
            customDialogsMenu,
            3,
            true
        )
    val customDialogsMenuSettings =
        addConfig(
            "Settings",
            customDialogsMenu,
            4,
            true
        )
    val customDialogsMenuProxy =
        addConfig(
            "MenuProxyTitle",
            customDialogsMenu,
            5,
            true
        )
    val customDialogsMenuAccount =
        addConfig(
            "AddAccount",
            customDialogsMenu,
            6,
            false
        )
    val customDialogsMenuMyProfile =
        addConfig(
            "MyProfile",
            customDialogsMenu,
            7,
            false
        )
    val sidebarSettingsActivity =
        addConfig(
            "SidebarSettingsActivity",
            ConfigItem.configTypeBool,
            true
        )
    val compactMessageMenuOptions =
        addConfig(
            "CompactMessageMenuOptions",
            ConfigItem.configTypeString,
            ""
        )
    val hiddenMessageMenuOptions =
        addConfig(
            "HiddenMessageMenuOptions",
            ConfigItem.configTypeString,
            ""
        )
    val showRecentForwardTab =
        addConfig(
            "ShowRecentForwardTab",
            ConfigItem.configTypeBool,
            false
        )
    val disableProfileAvatarBlur =
        addConfig(
            "DisableProfileAvatarBlur",
            ConfigItem.configTypeBool,
            false
        )
    val extendedFeatureUnlockedToken =
        addConfig(
            "ExtendedFeatureUnlockedToken",
            ConfigItem.configTypeString,
            ""
        )
    val disableAiEditor =
        addConfig(
            "DisableAiEditor",
            ConfigItem.configTypeBool,
            false
        )
    val disableGlareEffects =
        addConfig(
            "DisableGlareEffects",
            ConfigItem.configTypeBool,
            false
        )
    val liquidGlassAngle =
        addConfig(
            "LiquidGlassAngle",
            ConfigItem.configTypeInt,
            0
    )
    val liquidGlassIntensity =
        addConfig(
            "LiquidGlassIntensity",
            ConfigItem.configTypeInt,
            75
        )
    val disableGooeyAvatarAnimation =
        addConfig(
            "DisableGooeyAvatarAnimation",
            ConfigItem.configTypeBool,
            false
        )
    val inputTextAnimations = addConfig("InputTextAnimations", ConfigItem.configTypeBool, false)
    val inputAnimationStrength = addConfig("InputAnimationStrength", ConfigItem.configTypeInt, 2)
    val forceVideoNewRewindMethod =
        addConfig(
            "ForceVideoNewRewindMethod",
            ConfigItem.configTypeBool,
            false
        )
    val tabStyleStroke =
        addConfig(
            "TabStyleStroke",
            ConfigItem.configTypeBool,
            false
        )
    val addCommaAfterMention =
        addConfig(
            "AddCommaAfterMention",
            ConfigItem.configTypeBool,
            false
        )
    val useSystemFontInTitle =
        addConfig(
            "UseSystemFontInTitle",
            ConfigItem.configTypeBool,
            false
        )
    val materialDesign3ChatHeader =
        addConfig(
            "MaterialDesign3ChatHeader",
            ConfigItem.configTypeBool,
            false
        )
    val switchStyle =
        addConfig(
            "SwitchStyle",
            ConfigItem.configTypeInt,
            SwitchStyle.TELEGRAM.value
        )
    val disableChatListSwipeGesture =
        addConfig(
            "DisableChatListSwipeGesture",
            ConfigItem.configTypeBool,
            false
        )
    val globalDisableLinkPreviews =
        addConfig(
            "GlobalDisableLinkPreviews",
            ConfigItem.configTypeBool,
            false
        )
    val alwaysSendVideosInHD =
        addConfig(
            "AlwaysSendVideosInHD",
            ConfigItem.configTypeBool,
            false
        )
    val showChannelIcon =
        addConfig(
            "ShowChannelIcon",
            ConfigItem.configTypeBool,
            false
        )
    val hideSideShareButton =
        addConfig(
            "HideSideShareButton",
            ConfigItem.configTypeBool,
            false
        )
    val askBeforeSendingSticker =
        addConfig(
            "AskBeforeSendingSticker",
            ConfigItem.configTypeBool,
            false
        )
    val keepFormatting =
        addConfig(
            "KeepFormatting",
            ConfigItem.configTypeBool,
            true
        )
    val askBeforeSendingGIF =
        addConfig(
            "AskBeforeSendingGIF",
            ConfigItem.configTypeBool,
            false
        )
    val disableCommunityChatGrouping =
        addConfig(
            "DisableCommunityChatGrouping",
            ConfigItem.configTypeBool,
            false
        )
    val communityAvatarTapAction =
        addConfig(
            "CommunityAvatarTapAction",
            ConfigItem.configTypeInt,
            1
        )
    val useSystemNotificationColor =
        addConfig(
            "UseSystemNotificationColor",
            ConfigItem.configTypeBool,
            false
        )
    val adminActionsOnAvatarLongPress =
        addConfig(
            "AdminActionsOnAvatarLongPress",
            ConfigItem.configTypeBool,
            false
        )
    val adminActionsOnMentionLongPress =
        addConfig(
            "AdminActionsOnMentionLongPress",
            ConfigItem.configTypeBool,
            false
        )
    val deleteMessagesWhenRemovingMembers =
        addConfig(
            "DeleteMessagesWhenRemovingMembers",
            ConfigItem.configTypeBool,
            false
        )
    val stickerShape =
        addConfig(
            "StickerShape",
            ConfigItem.configTypeInt,
            0
        )
    val removeMessageTail =
        addConfig(
            "RemoveMessageTail",
            ConfigItem.configTypeBool,
            false
        )
    val homeLayoutVersion =
        addConfig(
            "HomeLayoutVersion",
            ConfigItem.configTypeInt,
            0
        )
    val homeBottomBarVisible =
        addConfig(
            "HomeBottomBarVisible",
            ConfigItem.configTypeBool,
            true
        )
    val homeBottomBarCustomTabs =
        addConfig(
            "HomeBottomBarCustomTabs",
            ConfigItem.configTypeBool,
            false
        )
    val homeBottomBarItems =
        addConfig(
            "HomeBottomBarItems",
            ConfigItem.configTypeString,
            "news,chats,contacts,settings,calls,profile"
        )
    val homeBottomBarHiddenItems =
        addConfig(
            "HomeBottomBarHiddenItems",
            ConfigItem.configTypeString,
            ""
        )
    val homeBottomBarShowLabels =
        addConfig(
            "HomeBottomBarShowLabels",
            ConfigItem.configTypeBool,
            true
        )
    val homeBottomBarWidthRatio =
        addConfig(
            "HomeBottomBarWidthRatio",
            ConfigItem.configTypeInt,
            0
        )
    val homeBottomBarAlignment =
        addConfig(
            "HomeBottomBarAlignment",
            ConfigItem.configTypeString,
            "center"
        )
    val homeTopSearchButtonVisible =
        addConfig(
            "HomeTopSearchButtonVisible",
            ConfigItem.configTypeBool,
            true
        )
    val homeTopPasscodeButtonVisible =
        addConfig(
            "HomeTopPasscodeButtonVisible",
            ConfigItem.configTypeBool,
            true
        )
    val homeTopDownloadButtonMode =
        addConfig(
            "HomeTopDownloadButtonMode",
            ConfigItem.configTypeString,
            "auto"
        )
    val homeTopProxyButtonVisible =
        addConfig(
            "HomeTopProxyButtonVisible",
            ConfigItem.configTypeBool,
            false
        )
    val homeTopMoreButtonVisible =
        addConfig(
            "HomeTopMoreButtonVisible",
            ConfigItem.configTypeBool,
            true
        )
    val showContactOriginalName =
        addConfig(
            "ShowContactOriginalName",
            ConfigItem.configTypeBool,
            false
        )
    val autoFetchContactOriginalName =
        addConfig(
            "AutoFetchContactOriginalName",
            ConfigItem.configTypeBool,
            false
        )
    val allowBotContactOriginalName =
        addConfig(
            "AllowBotContactOriginalName",
            ConfigItem.configTypeBool,
            false
        )
    val contactOriginalNameBot =
        addConfig(
            "ContactOriginalNameBot",
            ConfigItem.configTypeString,
            "MissRose_bot"
        )
    val deleteBotContactOriginalNameMessages =
        addConfig(
            "DeleteBotContactOriginalNameMessages",
            ConfigItem.configTypeBool,
            true
        )
    val contactOriginalNameBotConfirmed =
        addConfig(
            "ContactOriginalNameBotConfirmed",
            ConfigItem.configTypeBool,
            false
        )

    private fun addConfig(
        k: String,
        t: Int,
        d: Any?
    ): ConfigItem {
        val a =
            ConfigItem(
                k,
                t,
                d
            )
        configs.add(
            a
        )
        return a
    }

    private fun addConfig(
        k: String,
        t: ConfigItem,
        d: Int,
        e: Any?
    ): ConfigItem {
        val a =
            ConfigItemKeyLinked(
                k,
                t,
                d,
                e,
            )
        configs.add(
            a
        )
        return a
    }

    private fun checkMigrate() {
        // Split the legacy setting once, preserving independently saved choices.
        if (preferences.contains("DoubleTapAction")) {
            val legacyAction =
                preferences.getInt("DoubleTapAction", DoubleTap.DOUBLE_TAP_ACTION_NONE)
            val editor = preferences.edit()
            if (!preferences.contains(doubleTapActionIncoming.key)) {
                editor.putInt(
                    doubleTapActionIncoming.key,
                    if (legacyAction == DoubleTap.DOUBLE_TAP_ACTION_EDIT) DoubleTap.DOUBLE_TAP_ACTION_NONE else legacyAction
                )
            }
            if (!preferences.contains(doubleTapActionOutgoing.key)) {
                editor.putInt(doubleTapActionOutgoing.key, legacyAction)
            }
            editor.apply()
        }
        // Fold the legacy channel mute switch into the channel bottom button choice.
        if (preferences.contains("DisableChannelMuteButton")) {
            val editor = preferences.edit()
            if (!preferences.contains(channelBottomButton.key) &&
                preferences.getBoolean("DisableChannelMuteButton", false)
            ) {
                editor.putInt(channelBottomButton.key, ChannelBottomButton.HIDDEN.value)
            }
            editor.remove("DisableChannelMuteButton")
            editor.apply()
        }
        // The square avatar switch became the 0% end of the avatar corners slider.
        if (preferences.contains("ShowSquareAvatar")) {
            val legacySquare = preferences.getBoolean("ShowSquareAvatar", false)
            val editor = preferences.edit()
            if (legacySquare && !preferences.contains(avatarCorners.key)) {
                editor.putInt(avatarCorners.key, 0)
            }
            editor.remove("ShowSquareAvatar")
            editor.apply()
        }
    }

    fun loadConfig(
        force: Boolean
    ) {
        synchronized(
            sync
        ) {
            if (configLoaded && !force) {
                return
            }
            checkMigrate()
            for (i in configs.indices) {
                val o =
                    configs[i]
                if (o.type == ConfigItem.configTypeBool) {
                    o.value =
                        preferences.getBoolean(
                            o.key,
                            o.defaultValue as Boolean
                        )
                }
                if (o.type == ConfigItem.configTypeInt) {
                    o.value =
                        preferences.getInt(
                            o.key,
                            o.defaultValue as Int
                        )
                }
                if (o.type == ConfigItem.configTypeLong) {
                    o.value =
                        preferences.getLong(
                            o.key,
                            (o.defaultValue as Long)
                        )
                }
                if (o.type == ConfigItem.configTypeFloat) {
                    o.value =
                        preferences.getFloat(
                            o.key,
                            (o.defaultValue as Float)
                        )
                }
                if (o.type == ConfigItem.configTypeString) {
                    o.value =
                        preferences.getString(
                            o.key,
                            o.defaultValue as String
                        )
                }
                if (o.type == ConfigItem.configTypeSetInt) {
                    val ss =
                        preferences.getStringSet(
                            o.key,
                            HashSet()
                        )
                    val si =
                        HashSet<Int>()
                    for (s in ss!!) {
                        si.add(
                            s.toInt()
                        )
                    }
                    o.value =
                        si
                }
                if (o.type == ConfigItem.configTypeMapIntInt) {
                    val cv =
                        preferences.getString(
                            o.key,
                            ""
                        )
                    // Log.e("NC", String.format("Getting pref %s val %s", o.key, cv));
                    if (cv!!.isEmpty()) {
                        o.value =
                            HashMap<Int, Int>()
                    } else {
                        try {
                            val data =
                                Base64.decode(
                                    cv,
                                    Base64.DEFAULT
                                )
                            val ois =
                                ObjectInputStream(
                                    ByteArrayInputStream(
                                        data
                                    )
                                )
                            o.value =
                                ois.readObject() as HashMap<*, *>
                            if (o.value == null) {
                                o.value =
                                    HashMap<Int, Int>()
                            }
                            ois.close()
                        } catch (e: Exception) {
                            o.value =
                                HashMap<Int, Int>()
                        }
                    }
                }
                if (o.type == ConfigItem.configTypeBoolLinkInt) {
                    o as ConfigItemKeyLinked
                    o.changedFromKeyLinked(o.keyLinked.Int())
                }
            }
            configLoaded =
                true
        }
    }

    init {
        loadConfig(
            false
        )
    }
}
