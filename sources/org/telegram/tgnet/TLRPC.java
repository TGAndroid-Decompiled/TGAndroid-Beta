package org.telegram.tgnet;

import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
import org.telegram.tgnet.tl.TL_keyboard;
public class TLRPC {
    public static final int LAYER = 240;
    public static final int MESSAGE_FLAG_EDITED = 32768;
    public static final int MESSAGE_FLAG_FWD = 4;
    public static final int MESSAGE_FLAG_HAS_BOT_ID = 2048;
    public static final int MESSAGE_FLAG_HAS_ENTITIES = 128;
    public static final int MESSAGE_FLAG_HAS_FROM_ID = 256;
    public static final int MESSAGE_FLAG_HAS_MARKUP = 64;
    public static final int MESSAGE_FLAG_HAS_MEDIA = 512;
    public static final int MESSAGE_FLAG_HAS_VIEWS = 1024;
    public static final int MESSAGE_FLAG_REPLY = 8;

    public static abstract class Audio extends TLObject {
        public long access_hash;
        public int date;
        public int dc_id;
        public int duration;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String mime_type;
        public int size;
        public long user_id;

        public static Audio TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_audio_old2;
            switch (i) {
                case -945003370:
                    tL_audio_old2 = new TL_audio_old2();
                    break;
                case -102543275:
                    tL_audio_old2 = new TL_audio_layer45();
                    break;
                case 1114908135:
                    tL_audio_old2 = new TL_audio_old();
                    break;
                case 1431655926:
                    tL_audio_old2 = new TL_audioEncrypted();
                    break;
                case 1483311320:
                    tL_audio_old2 = new TL_audioEmpty_layer45();
                    break;
                default:
                    tL_audio_old2 = null;
                    break;
            }
            return (Audio) TLObject.TLdeserialize(Audio.class, tL_audio_old2, inputSerializedData, i, z);
        }
    }

    public static abstract class ChannelParticipant extends TLObject {
        public jqb admin_rights;
        public TL_channelAdminRights_layer92 admin_rights_layer92;
        public TL_chatBannedRights banned_rights;
        public TL_channelBannedRights_layer92 banned_rights_layer92;
        public boolean can_edit;
        public int date;
        public int flags;
        public long inviter_id;
        public long kicked_by;
        public boolean left;
        public bnc peer;
        public long promoted_by;
        public String rank;
        public boolean self;
        public int subscription_until_date;
        public long user_id;
        public boolean via_invite;

        public static ChannelParticipant TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_channelParticipantCreator_layer118;
            switch (i) {
                case -2138237532:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator_layer118();
                    break;
                case -1933187430:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantKicked_layer67();
                    break;
                case -1861910545:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantModerator_layer67();
                    break;
                case -1743180447:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantEditor_layer67();
                    break;
                case -1557620115:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer131();
                    break;
                case -1473271656:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin_layer92();
                    break;
                case -1454929382:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf();
                    break;
                case -1072953408:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant_layer185();
                    break;
                case -1010402965:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantLeft_layer125();
                    break;
                case -885426663:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant_layer222();
                    break;
                case -859915345:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin_layer131();
                    break;
                case -705647215:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned();
                    break;
                case -471670279:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator_layer103();
                    break;
                case 367766557:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant_layer131();
                    break;
                case 453242886:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantLeft();
                    break;
                case 466961494:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant();
                    break;
                case 470789295:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer125();
                    break;
                case 573315206:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer92();
                    break;
                case 682146919:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer133();
                    break;
                case 803602899:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator();
                    break;
                case 885242707:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin();
                    break;
                case 900251559:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer185();
                    break;
                case 1149094475:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator_layer131();
                    break;
                case 1331723247:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer222();
                    break;
                case 1352785878:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer131();
                    break;
                case 1571450403:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin_layer103();
                    break;
                case 1844969806:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer222();
                    break;
                default:
                    tL_channelParticipantCreator_layer118 = null;
                    break;
            }
            return (ChannelParticipant) TLObject.TLdeserialize(ChannelParticipant.class, tL_channelParticipantCreator_layer118, inputSerializedData, i, z);
        }
    }

    public static abstract class ContactLink_layer101 extends TLObject {
        public static ContactLink_layer101 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_contactLinkContact;
            if (i != -721239344) {
                if (i != -17968211) {
                    if (i != 1599050311) {
                        tL_contactLinkContact = null;
                    } else {
                        tL_contactLinkContact = new TL_contactLinkUnknown();
                    }
                } else {
                    tL_contactLinkContact = new TL_contactLinkNone();
                }
            } else {
                tL_contactLinkContact = new TL_contactLinkContact();
            }
            return (ContactLink_layer101) TLObject.TLdeserialize(ContactLink_layer101.class, tL_contactLinkContact, inputSerializedData, i, z);
        }
    }

    public static abstract class DecryptedMessage extends TLObject {
        public DecryptedMessageAction action;
        public ArrayList<fec> entities = new ArrayList<>();
        public int flags;
        public long grouped_id;
        public DecryptedMessageMedia media;
        public String message;
        public byte[] random_bytes;
        public long random_id;
        public long reply_to_random_id;
        public boolean silent;
        public int ttl;
        public String via_bot_name;

        public static DecryptedMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_decryptedMessage;
            switch (i) {
                case -1848883596:
                    tL_decryptedMessage = new TL_decryptedMessage();
                    break;
                case -1438109059:
                    tL_decryptedMessage = new TL_decryptedMessageService_layer8();
                    break;
                case 528568095:
                    tL_decryptedMessage = new TL_decryptedMessage_layer8();
                    break;
                case 541931640:
                    tL_decryptedMessage = new TL_decryptedMessage_layer17();
                    break;
                case 917541342:
                    tL_decryptedMessage = new TL_decryptedMessage_layer45();
                    break;
                case 1930838368:
                    tL_decryptedMessage = new TL_decryptedMessageService();
                    break;
                default:
                    tL_decryptedMessage = null;
                    break;
            }
            return (DecryptedMessage) TLObject.TLdeserialize(DecryptedMessage.class, tL_decryptedMessage, inputSerializedData, i, z);
        }
    }

    public static abstract class DecryptedMessageAction extends TLObject {
        public uuc action;
        public int end_seq_no;
        public long exchange_id;
        public byte[] g_a;
        public byte[] g_b;
        public long key_fingerprint;
        public int layer;
        public ArrayList<Long> random_ids = new ArrayList<>();
        public int start_seq_no;
        public int ttl_seconds;

        public static DecryptedMessageAction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_decryptedMessageActionScreenshotMessages;
            switch (i) {
                case -1967000459:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionScreenshotMessages();
                    break;
                case -1586283796:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionSetMessageTTL();
                    break;
                case -1473258141:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionNoop();
                    break;
                case -860719551:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionTyping();
                    break;
                case -586814357:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionAbortKey();
                    break;
                case -332526693:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionCommitKey();
                    break;
                case -217806717:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionNotifyLayer();
                    break;
                case -204906213:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionRequestKey();
                    break;
                case 206520510:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionReadMessages();
                    break;
                case 1360072880:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionResend();
                    break;
                case 1700872964:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionDeleteMessages();
                    break;
                case 1729750108:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionFlushHistory();
                    break;
                case 1877046107:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionAcceptKey();
                    break;
                default:
                    tL_decryptedMessageActionScreenshotMessages = null;
                    break;
            }
            return (DecryptedMessageAction) TLObject.TLdeserialize(DecryptedMessageAction.class, tL_decryptedMessageActionScreenshotMessages, inputSerializedData, i, z);
        }
    }

    public static abstract class DecryptedMessageMedia extends TLObject {
        public double _long;
        public long access_hash;
        public String address;
        public ArrayList<jvb> attributes = new ArrayList<>();
        public String caption;
        public int date;
        public int dc_id;
        public int duration;
        public String file_name;
        public String first_name;
        public int h;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String last_name;
        public double lat;
        public String mime_type;
        public String phone_number;
        public String provider;
        public long size;
        public int thumb_h;
        public int thumb_w;
        public String title;
        public String url;
        public long user_id;
        public String venue_id;
        public int w;

        public static DecryptedMessageMedia TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_decryptedMessageMediaVenue;
            switch (i) {
                case -1978796689:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVenue();
                    break;
                case -1760785394:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVideo();
                    break;
                case -1332395189:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaDocument_layer8();
                    break;
                case -452652584:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaWebPage();
                    break;
                case -235238024:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaPhoto();
                    break;
                case -90853155:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaExternalDocument();
                    break;
                case 144661578:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaEmpty();
                    break;
                case 846826124:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaPhoto_layer8();
                    break;
                case 893913689:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaGeoPoint();
                    break;
                case 1290694387:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVideo_layer8();
                    break;
                case 1380598109:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVideo_layer17();
                    break;
                case 1474341323:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaAudio();
                    break;
                case 1485441687:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaContact();
                    break;
                case 1619031439:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaAudio_layer8();
                    break;
                case 1790809986:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaDocument();
                    break;
                case 2063502050:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaDocument_layer101();
                    break;
                default:
                    tL_decryptedMessageMediaVenue = null;
                    break;
            }
            return (DecryptedMessageMedia) TLObject.TLdeserialize(DecryptedMessageMedia.class, tL_decryptedMessageMediaVenue, inputSerializedData, i, z);
        }
    }

    public static abstract class Document extends TLObject {
        public long access_hash;
        public int date;
        public int dc_id;
        public String file_name;
        public String file_name_fixed;
        public byte[] file_reference;
        public int flags;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String localPath;
        public String localThumbPath;
        public String mime_type;
        public long size;
        public long user_id;
        public int version;
        public ArrayList<PhotoSize> thumbs = new ArrayList<>();
        public ArrayList<dbd> video_thumbs = new ArrayList<>();
        public ArrayList<jvb> attributes = new ArrayList<>();

        public static Document TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_document_layer82;
            switch (i) {
                case -2027738169:
                    tL_document_layer82 = new TL_document_layer82();
                    break;
                case -1881881384:
                    tL_document_layer82 = new TL_document();
                    break;
                case -1683841855:
                    tL_document_layer82 = new TL_document_layer113();
                    break;
                case -1627626714:
                    tL_document_layer82 = new TL_document_old();
                    break;
                case -106717361:
                    tL_document_layer82 = new TL_document_layer53();
                    break;
                case 512177195:
                    tL_document_layer82 = new TL_document_layer142();
                    break;
                case 922273905:
                    tL_document_layer82 = new TL_documentEmpty();
                    break;
                case 1431655766:
                    tL_document_layer82 = new TL_documentEncrypted_old();
                    break;
                case 1431655768:
                    tL_document_layer82 = new TL_documentEncrypted();
                    break;
                case 1498631756:
                    tL_document_layer82 = new TL_document_layer92();
                    break;
                default:
                    tL_document_layer82 = null;
                    break;
            }
            Document document = (Document) TLObject.TLdeserialize(Document.class, tL_document_layer82, inputSerializedData, i, z);
            if (document != null) {
                document.file_name_fixed = le4.D(document);
            }
            return document;
        }
    }

    public static abstract class EncryptedChat extends TLObject {
        public byte[] a_or_b;
        public long access_hash;
        public long admin_id;
        public byte[] auth_key;
        public int date;
        public long exchange_id;
        public int flags;
        public int folder_id;
        public byte[] future_auth_key;
        public long future_key_fingerprint;
        public byte[] g_a;
        public byte[] g_a_or_b;
        public boolean history_deleted;
        public int id;
        public int in_seq_no;
        public int key_create_date;
        public long key_fingerprint;
        public byte[] key_hash;
        public short key_use_count_in;
        public short key_use_count_out;
        public int layer;
        public int mtproto_seq;
        public byte[] nonce;
        public long participant_id;
        public int seq_in;
        public int seq_out;
        public int ttl;
        public long user_id;

        public static EncryptedChat TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_encryptedChatEmpty;
            switch (i) {
                case -1417756512:
                    tL_encryptedChatEmpty = new TL_encryptedChatEmpty();
                    break;
                case -931638658:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested_layer115();
                    break;
                case -94974410:
                    tL_encryptedChatEmpty = new TL_encryptedChat_layer131();
                    break;
                case -39213129:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested_old();
                    break;
                case 332848423:
                    tL_encryptedChatEmpty = new TL_encryptedChatDiscarded_layer122();
                    break;
                case 505183301:
                    tL_encryptedChatEmpty = new TL_encryptedChatDiscarded();
                    break;
                case 1006044124:
                    tL_encryptedChatEmpty = new TL_encryptedChatWaiting_layer131();
                    break;
                case 1223809356:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested();
                    break;
                case 1643173063:
                    tL_encryptedChatEmpty = new TL_encryptedChat();
                    break;
                case 1651608194:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested_layer131();
                    break;
                case 1711395151:
                    tL_encryptedChatEmpty = new TL_encryptedChat_old();
                    break;
                case 1722964307:
                    tL_encryptedChatEmpty = new TL_encryptedChatWaiting();
                    break;
                default:
                    tL_encryptedChatEmpty = null;
                    break;
            }
            return (EncryptedChat) TLObject.TLdeserialize(EncryptedChat.class, tL_encryptedChatEmpty, inputSerializedData, i, z);
        }
    }

    public static abstract class FileLocation extends TLObject {
        public int dc_id;
        public byte[] file_reference;
        public byte[] iv;
        public byte[] key;
        public int local_id;
        public long secret;
        public long volume_id;

        public static FileLocation TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_fileLocationToBeDeprecated;
            switch (i) {
                case -1132476723:
                    tL_fileLocationToBeDeprecated = new TL_fileLocationToBeDeprecated();
                    break;
                case 152900075:
                    tL_fileLocationToBeDeprecated = new TL_fileLocation_layer97();
                    break;
                case 1406570614:
                    tL_fileLocationToBeDeprecated = new TL_fileLocation_layer82();
                    break;
                case 1431655764:
                    tL_fileLocationToBeDeprecated = new TL_fileEncryptedLocation();
                    break;
                case 2086234950:
                    tL_fileLocationToBeDeprecated = new TL_fileLocationUnavailable();
                    break;
                default:
                    tL_fileLocationToBeDeprecated = null;
                    break;
            }
            return (FileLocation) TLObject.TLdeserialize(FileLocation.class, tL_fileLocationToBeDeprecated, inputSerializedData, i, z);
        }
    }

    public static abstract class Photo extends TLObject {
        public long access_hash;
        public String caption;
        public int date;
        public int dc_id;
        public byte[] file_reference;
        public int flags;
        public lyb geo;
        public boolean has_stickers;
        public long id;
        public long user_id;
        public ArrayList<PhotoSize> sizes = new ArrayList<>();
        public ArrayList<dbd> video_sizes = new ArrayList<>();

        public static Photo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_photo_layer82;
            switch (i) {
                case -1836524247:
                    tL_photo_layer82 = new TL_photo_layer82();
                    break;
                case -1673036328:
                    tL_photo_layer82 = new TL_photo_layer97();
                    break;
                case -1014792074:
                    tL_photo_layer82 = new TL_photo_old2();
                    break;
                case -840088834:
                    tL_photo_layer82 = new TL_photo_layer55();
                    break;
                case -797637467:
                    tL_photo_layer82 = new TL_photo_layer115();
                    break;
                case -82216347:
                    tL_photo_layer82 = new TL_photo();
                    break;
                case 582313809:
                    tL_photo_layer82 = new TL_photo_old();
                    break;
                case 590459437:
                    tL_photo_layer82 = new TL_photoEmpty();
                    break;
                default:
                    tL_photo_layer82 = null;
                    break;
            }
            return (Photo) TLObject.TLdeserialize(Photo.class, tL_photo_layer82, inputSerializedData, i, z);
        }
    }

    public static abstract class ReplyMarkup extends TLObject {
        public int flags;
        public boolean force_reply;
        public boolean is_persistent;
        public String placeholder;
        public boolean resize;
        public boolean selective;
        public boolean single_use;

        public static ReplyMarkup TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ReplyMarkup) TLObject.TLdeserialize(ReplyMarkup.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static ReplyMarkup fromConstructor(int i) {
            switch (i) {
                case -2049074735:
                    return new TL_replyKeyboardMarkup();
                case -2035021048:
                    return new TL_replyKeyboardForceReply();
                case -1606526075:
                    return new TL_replyKeyboardHide();
                case -1297000592:
                    return new TL_replyInlineMarkup();
                case -200242528:
                    return new TL_replyKeyboardForceReply_layer129();
                case 889353612:
                    return new TL_replyKeyboardMarkup_layer129();
                case 1218642516:
                    return new TL_replyInlineMarkup_layer228();
                case 1492647094:
                    return new TL_replyInlineMarkup_layer228_old();
                default:
                    return null;
            }
        }
    }

    public static class RequestPeerType extends TLObject {
        public jqb bot_admin_rights;
        public Boolean bot_participant;
        public Boolean creator;
        public int flags;
        public Boolean forum;
        public Boolean has_username;
        public jqb user_admin_rights;

        public static RequestPeerType TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_requestPeerTypeChat;
            switch (i) {
                case -906990053:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeChat();
                    break;
                case 865857388:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeBroadcast();
                    break;
                case 1048699000:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeCreateBot();
                    break;
                case 1597737472:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeUser();
                    break;
                default:
                    tL_requestPeerTypeChat = null;
                    break;
            }
            return (RequestPeerType) TLObject.TLdeserialize(RequestPeerType.class, tL_requestPeerTypeChat, inputSerializedData, i, z);
        }
    }

    public static class TL_appWebViewResultUrl extends TLObject {
        public static final int constructor = 1008422669;
        public String url;

        public static TL_appWebViewResultUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_appWebViewResultUrl tL_appWebViewResultUrl;
            if (1008422669 != i) {
                tL_appWebViewResultUrl = null;
            } else {
                tL_appWebViewResultUrl = new TL_appWebViewResultUrl();
            }
            return (TL_appWebViewResultUrl) TLObject.TLdeserialize(TL_appWebViewResultUrl.class, tL_appWebViewResultUrl, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1008422669);
            outputSerializedData.writeString(this.url);
        }
    }

    public static class TL_attachMenuBot_layer162 extends qkb {
        public static final int constructor = -928371502;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.inactive = TLObject.hasFlag(readInt32, 1);
            this.has_settings = TLObject.hasFlag(this.flags, 2);
            this.request_write_access = TLObject.hasFlag(this.flags, 4);
            this.bot_id = inputSerializedData.readInt64(z);
            this.short_name = inputSerializedData.readString(z);
            this.peer_types = Vector.deserializeEnum(inputSerializedData, new une((byte) 1), z);
            this.icons = Vector.deserialize(inputSerializedData, new une((byte) 2), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-928371502);
            int flag = TLObject.setFlag(this.flags, 1, this.inactive);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.has_settings);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.request_write_access);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeString(this.short_name);
            Vector.serializeEnum(outputSerializedData, this.peer_types);
            Vector.serialize(outputSerializedData, this.icons);
        }
    }

    public static class TL_audioEmpty_layer45 extends Audio {
        public static final int constructor = 1483311320;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1483311320);
            outputSerializedData.writeInt64(this.id);
        }
    }

    public static class TL_audioEncrypted extends TL_audio_layer45 {
        public static final int constructor = 1431655926;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655926);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_audio_layer45 extends Audio {
        public static final int constructor = -102543275;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-102543275);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_audio_old extends TL_audio_layer45 {
        public static final int constructor = 1114908135;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1114908135);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_audio_old2 extends TL_audio_layer45 {
        public static final int constructor = -945003370;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-945003370);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_channelAdminLogEventActionChangeTheme extends tnb {
        public static final int constructor = -26672755;
        public String new_value;
        public String prev_value;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.prev_value = inputSerializedData.readString(z);
            this.new_value = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-26672755);
            outputSerializedData.writeString(this.prev_value);
            outputSerializedData.writeString(this.new_value);
        }
    }

    public static class TL_channelAdminRights_layer92 extends TLObject {
        public static final int constructor = 1568467877;
        public boolean add_admins;
        public boolean ban_users;
        public boolean change_info;
        public boolean delete_messages;
        public boolean edit_messages;
        public int flags;
        public boolean invite_users;
        public boolean manage_call;
        public boolean pin_messages;
        public boolean post_messages;

        public static TL_channelAdminRights_layer92 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_channelAdminRights_layer92 tL_channelAdminRights_layer92;
            if (1568467877 != i) {
                tL_channelAdminRights_layer92 = null;
            } else {
                tL_channelAdminRights_layer92 = new TL_channelAdminRights_layer92();
            }
            return (TL_channelAdminRights_layer92) TLObject.TLdeserialize(TL_channelAdminRights_layer92.class, tL_channelAdminRights_layer92, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.change_info = TLObject.hasFlag(readInt32, 1);
            this.post_messages = TLObject.hasFlag(this.flags, 2);
            this.edit_messages = TLObject.hasFlag(this.flags, 4);
            this.delete_messages = TLObject.hasFlag(this.flags, 8);
            this.ban_users = TLObject.hasFlag(this.flags, 16);
            this.invite_users = TLObject.hasFlag(this.flags, 32);
            this.pin_messages = TLObject.hasFlag(this.flags, 128);
            this.add_admins = TLObject.hasFlag(this.flags, 512);
            this.manage_call = TLObject.hasFlag(this.flags, 1024);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1568467877);
            int flag = TLObject.setFlag(this.flags, 1, this.change_info);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.post_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.edit_messages);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.delete_messages);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.ban_users);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.invite_users);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.pin_messages);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.add_admins);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 1024, this.manage_call);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
        }
    }

    public static class TL_channelBannedRights_layer92 extends TLObject {
        public static final int constructor = 1489977929;
        public boolean embed_links;
        public int flags;
        public boolean send_games;
        public boolean send_gifs;
        public boolean send_inline;
        public boolean send_media;
        public boolean send_messages;
        public boolean send_stickers;
        public int until_date;
        public boolean view_messages;

        public static TL_channelBannedRights_layer92 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_channelBannedRights_layer92 tL_channelBannedRights_layer92;
            if (1489977929 != i) {
                tL_channelBannedRights_layer92 = null;
            } else {
                tL_channelBannedRights_layer92 = new TL_channelBannedRights_layer92();
            }
            return (TL_channelBannedRights_layer92) TLObject.TLdeserialize(TL_channelBannedRights_layer92.class, tL_channelBannedRights_layer92, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.view_messages = TLObject.hasFlag(readInt32, 1);
            this.send_messages = TLObject.hasFlag(this.flags, 2);
            this.send_media = TLObject.hasFlag(this.flags, 4);
            this.send_stickers = TLObject.hasFlag(this.flags, 8);
            this.send_gifs = TLObject.hasFlag(this.flags, 16);
            this.send_games = TLObject.hasFlag(this.flags, 32);
            this.send_inline = TLObject.hasFlag(this.flags, 64);
            this.embed_links = TLObject.hasFlag(this.flags, 128);
            this.until_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1489977929);
            int flag = TLObject.setFlag(this.flags, 1, this.view_messages);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.send_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.send_media);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.send_stickers);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.send_gifs);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.send_games);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.send_inline);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.embed_links);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.until_date);
        }
    }

    public static class TL_channelFull_layer101 extends mqb {
        public static final int constructor = -1736252138;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.linked_chat_id = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1736252138);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.can_view_stats);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.online_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32((int) this.linked_chat_id);
            }
            outputSerializedData.writeInt32(this.pts);
        }
    }

    public static class TL_channelFull_layer103 extends mqb {
        public static final int constructor = 277964371;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, 4096);
            this.can_set_location = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.linked_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(277964371);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.can_view_stats);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 65536, this.can_set_location);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.online_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt32((int) this.linked_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.pts);
        }
    }

    public static class TL_channelFull_layer110 extends mqb {
        public static final int constructor = 763976820;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, 4096);
            this.can_set_location = TLObject.hasFlag(this.flags, 65536);
            this.has_scheduled = TLObject.hasFlag(this.flags, 524288);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.linked_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.slowmode_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.slowmode_next_send_date = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(763976820);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.can_view_stats);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 65536, this.can_set_location);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 524288, this.has_scheduled);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.online_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt32((int) this.linked_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.slowmode_seconds);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt32(this.slowmode_next_send_date);
            }
            outputSerializedData.writeInt32(this.pts);
        }
    }

    public static class TL_channelFull_layer176 extends mqb {
        public static final int constructor = 1745581884;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_set_location = TLObject.hasFlag(this.flags, 65536);
            this.has_scheduled = TLObject.hasFlag(this.flags, 524288);
            this.can_view_stats = TLObject.hasFlag(this.flags, 1048576);
            this.blocked = TLObject.hasFlag(this.flags, 4194304);
            int readInt322 = inputSerializedData.readInt32(z);
            this.flags2 = readInt322;
            this.can_delete_channel = TLObject.hasFlag(readInt322, 1);
            this.antispam = TLObject.hasFlag(this.flags2, 2);
            this.participants_hidden = TLObject.hasFlag(this.flags2, 4);
            this.translations_disabled = TLObject.hasFlag(this.flags2, 8);
            this.stories_pinned_available = TLObject.hasFlag(this.flags2, 32);
            this.view_forum_as_messages = TLObject.hasFlag(this.flags2, 64);
            this.id = inputSerializedData.readInt64(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8388608)) {
                this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.linked_chat_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.slowmode_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.slowmode_next_send_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.stats_dc = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2097152)) {
                this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                this.ttl_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 33554432)) {
                this.pending_suggestions = Vector.deserializeString(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 67108864)) {
                this.groupcall_default_join_as = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 134217728)) {
                this.theme_emoticon = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 268435456)) {
                this.requests_pending = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 268435456)) {
                this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 536870912)) {
                this.default_send_as = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.available_reactions = zsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                this.stories = qnc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                this.wallpaper = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                this.boosts_applied = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                this.boosts_unrestrict = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 1024)) {
                this.emojiset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1745581884);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 65536, this.can_set_location);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 524288, this.has_scheduled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 1048576, this.can_view_stats);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 4194304, this.blocked);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            int flag9 = TLObject.setFlag(this.flags2, 1, this.can_delete_channel);
            this.flags2 = flag9;
            int flag10 = TLObject.setFlag(flag9, 2, this.antispam);
            this.flags2 = flag10;
            int flag11 = TLObject.setFlag(flag10, 4, this.participants_hidden);
            this.flags2 = flag11;
            int flag12 = TLObject.setFlag(flag11, 8, this.translations_disabled);
            this.flags2 = flag12;
            int flag13 = TLObject.setFlag(flag12, 32, this.stories_pinned_available);
            this.flags2 = flag13;
            int flag14 = TLObject.setFlag(flag13, 64, this.view_forum_as_messages);
            this.flags2 = flag14;
            outputSerializedData.writeInt32(flag14);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.online_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8388608)) {
                this.exported_invite.serializeToStream(outputSerializedData);
            }
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt64(this.linked_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.slowmode_seconds);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt32(this.slowmode_next_send_date);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.stats_dc);
            }
            outputSerializedData.writeInt32(this.pts);
            if (TLObject.hasFlag(this.flags, 2097152)) {
                this.call.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                outputSerializedData.writeInt32(this.ttl_period);
            }
            if (TLObject.hasFlag(this.flags, 33554432)) {
                Vector.serializeString(outputSerializedData, this.pending_suggestions);
            }
            if (TLObject.hasFlag(this.flags, 67108864)) {
                this.groupcall_default_join_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 134217728)) {
                outputSerializedData.writeString(this.theme_emoticon);
            }
            if (TLObject.hasFlag(this.flags, 268435456)) {
                outputSerializedData.writeInt32(this.requests_pending);
            }
            if (TLObject.hasFlag(this.flags, 268435456)) {
                Vector.serializeLong(outputSerializedData, this.recent_requesters);
            }
            if (TLObject.hasFlag(this.flags, 536870912)) {
                this.default_send_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.available_reactions.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                this.stories.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                this.wallpaper.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                outputSerializedData.writeInt32(this.boosts_applied);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                outputSerializedData.writeInt32(this.boosts_unrestrict);
            }
            if (TLObject.hasFlag(this.flags2, 1024)) {
                this.emojiset.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_channelFull_layer48 extends mqb {
        public static final int constructor = -1640751649;
        private int unread_important_count;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_important_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1640751649);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_important_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
        }
    }

    public static class TL_channelFull_layer52 extends mqb {
        public static final int constructor = -1749097118;
        private int unread_important_count;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_important_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1749097118);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_important_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
        }
    }

    public static class TL_channelFull_layer67 extends mqb {
        public static final int constructor = -1009430225;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1009430225);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
        }
    }

    public static class TL_channelFull_layer89 extends mqb {
        public static final int constructor = -877254512;
        private int call_msg_id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.call_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-877254512);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.call_msg_id);
            }
        }
    }

    public static class TL_channelFull_layer98 extends mqb {
        public static final int constructor = 478652186;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(478652186);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.can_view_stats);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.online_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
        }
    }

    public static class TL_channelFull_layer99 extends mqb {
        public static final int constructor = 56920439;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(56920439);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.can_view_stats);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.online_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.migrated_from_max_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.available_min_id);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            outputSerializedData.writeInt32(this.pts);
        }
    }

    public static class TL_channelFull_old extends mqb {
        public static final int constructor = -88925533;
        private int unread_important_count;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_important_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-88925533);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_important_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipant extends ChannelParticipant {
        public static final int constructor = 466961494;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(466961494);
            int i = this.flags;
            if (this.rank != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 4, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantAdmin extends ChannelParticipant {
        public static final int constructor = 885242707;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt64(z);
            }
            this.promoted_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(885242707);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.self);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.inviter_id);
            }
            outputSerializedData.writeInt64(this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantAdmin_layer103 extends TL_channelParticipantAdmin {
        public static final int constructor = 1571450403;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt32(z);
            }
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1571450403);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.self);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.inviter_id);
            }
            outputSerializedData.writeInt32((int) this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantAdmin_layer131 extends TL_channelParticipantAdmin {
        public static final int constructor = -859915345;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt32(z);
            }
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-859915345);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.self);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.inviter_id);
            }
            outputSerializedData.writeInt32((int) this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantAdmin_layer92 extends TL_channelParticipantAdmin {
        public static final int constructor = -1473271656;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.admin_rights_layer92 = TLdeserialize;
            this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1473271656);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32((int) this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights_layer92.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantBanned extends ChannelParticipant {
        public static final int constructor = -705647215;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-705647215);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            if (this.rank == null) {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 4, z);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantBanned_layer125 extends TL_channelParticipantBanned {
        public static final int constructor = 470789295;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(470789295);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantBanned_layer131 extends TL_channelParticipantBanned {
        public static final int constructor = 1352785878;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1352785878);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantBanned_layer222 extends TL_channelParticipantBanned {
        public static final int constructor = 1844969806;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1844969806);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantBanned_layer92 extends TL_channelParticipantBanned {
        public static final int constructor = 573315206;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            TL_channelBannedRights_layer92 TLdeserialize = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.banned_rights_layer92 = TLdeserialize;
            this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(573315206);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights_layer92.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantCreator extends ChannelParticipant {
        public static final int constructor = 803602899;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(803602899);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.peer.user_id);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantCreator_layer103 extends TL_channelParticipantCreator {
        public static final int constructor = -471670279;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-471670279);
            outputSerializedData.writeInt32((int) this.peer.user_id);
        }
    }

    public static class TL_channelParticipantCreator_layer118 extends TL_channelParticipantCreator {
        public static final int constructor = -2138237532;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2138237532);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantCreator_layer131 extends TL_channelParticipantCreator {
        public static final int constructor = 1149094475;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1149094475);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantEditor_layer67 extends TL_channelParticipantAdmin {
        public static final int constructor = -1743180447;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1743180447);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipantKicked_layer67 extends ChannelParticipant {
        public static final int constructor = -1933187430;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1933187430);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipantLeft extends ChannelParticipant {
        public static final int constructor = 453242886;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(453242886);
            this.peer.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_channelParticipantLeft_layer125 extends TL_channelParticipantLeft {
        public static final int constructor = -1010402965;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1010402965);
            outputSerializedData.writeInt32((int) this.peer.user_id);
        }
    }

    public static class TL_channelParticipantModerator_layer67 extends TL_channelParticipantAdmin {
        public static final int constructor = -1861910545;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1861910545);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipantSelf extends ChannelParticipant {
        public static final int constructor = -1454929382;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_invite = TLObject.hasFlag(readInt32, 1);
            this.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1454929382);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.via_invite);
            this.flags = flag;
            if (this.rank == null) {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 4, z);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    public static class TL_channelParticipantSelf_layer131 extends TL_channelParticipantSelf {
        public static final int constructor = -1557620115;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1557620115);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipantSelf_layer133 extends ChannelParticipant {
        public static final int constructor = 682146919;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(682146919);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipantSelf_layer185 extends TL_channelParticipantSelf {
        public static final int constructor = 900251559;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_invite = TLObject.hasFlag(readInt32, 1);
            this.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(900251559);
            int flag = TLObject.setFlag(this.flags, 1, this.via_invite);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipantSelf_layer222 extends TL_channelParticipantSelf {
        public static final int constructor = 1331723247;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_invite = TLObject.hasFlag(readInt32, 1);
            this.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1331723247);
            int flag = TLObject.setFlag(this.flags, 1, this.via_invite);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
        }
    }

    public static class TL_channelParticipant_layer131 extends TL_channelParticipant {
        public static final int constructor = 367766557;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(367766557);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipant_layer185 extends TL_channelParticipant {
        public static final int constructor = -1072953408;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1072953408);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_channelParticipant_layer222 extends TL_channelParticipant {
        public static final int constructor = -885426663;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-885426663);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
        }
    }

    public static class TL_channel_layer166 extends gtb {
        public static final int constructor = 427944574;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.min = TLObject.hasFlag(this.flags, 4096);
            this.scam = TLObject.hasFlag(this.flags, 524288);
            this.has_link = TLObject.hasFlag(this.flags, 1048576);
            this.has_geo = TLObject.hasFlag(this.flags, 2097152);
            this.slowmode_enabled = TLObject.hasFlag(this.flags, 4194304);
            this.call_active = TLObject.hasFlag(this.flags, 8388608);
            this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
            this.fake = TLObject.hasFlag(this.flags, 33554432);
            this.gigagroup = TLObject.hasFlag(this.flags, 67108864);
            this.noforwards = TLObject.hasFlag(this.flags, 134217728);
            this.join_to_send = TLObject.hasFlag(this.flags, 268435456);
            this.join_request = TLObject.hasFlag(this.flags, 536870912);
            this.forum = TLObject.hasFlag(this.flags, 1073741824);
            int readInt322 = inputSerializedData.readInt32(z);
            this.flags2 = readInt322;
            this.stories_hidden = TLObject.hasFlag(readInt322, 2);
            this.stories_hidden_min = TLObject.hasFlag(this.flags2, 4);
            this.stories_unavailable = TLObject.hasFlag(this.flags2, 8);
            this.id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une((byte) 4), z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.default_banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new une((byte) 5), z);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                ?? tLObject = new TLObject();
                this.stories_max_id = tLObject;
                tLObject.flags |= 1;
                tLObject.max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                dnc dncVar = new dnc();
                this.color = dncVar;
                dncVar.flags |= 1;
                dncVar.color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                dnc dncVar2 = this.color;
                if (dncVar2 == null) {
                    dncVar2 = new dnc();
                    this.color = dncVar2;
                }
                dncVar2.background_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            long j;
            int i;
            int i2;
            outputSerializedData.writeInt32(427944574);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.left);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.broadcast);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.verified);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 256, this.megagroup);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 512, this.restricted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 2048, this.signatures);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 4096, this.min);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 524288, this.scam);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.has_link);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 2097152, this.has_geo);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 4194304, this.slowmode_enabled);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 8388608, this.call_active);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 16777216, this.call_not_empty);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, 33554432, this.fake);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, 67108864, this.gigagroup);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, 134217728, this.noforwards);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, 268435456, this.join_to_send);
            this.flags = flag18;
            int flag19 = TLObject.setFlag(flag18, 536870912, this.join_request);
            this.flags = flag19;
            int flag20 = TLObject.setFlag(flag19, 1073741824, this.forum);
            this.flags = flag20;
            outputSerializedData.writeInt32(flag20);
            int flag21 = TLObject.setFlag(this.flags2, 2, this.stories_hidden);
            this.flags2 = flag21;
            int flag22 = TLObject.setFlag(flag21, 4, this.stories_hidden_min);
            this.flags2 = flag22;
            int flag23 = TLObject.setFlag(flag22, 8, this.stories_unavailable);
            this.flags2 = flag23;
            outputSerializedData.writeInt32(flag23);
            outputSerializedData.writeInt64(this.id);
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, this.restriction_reason);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.default_banned_rights.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                Vector.serialize(outputSerializedData, this.usernames);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                grc grcVar = this.stories_max_id;
                if (grcVar == null) {
                    i2 = 0;
                } else {
                    i2 = grcVar.max_id;
                }
                outputSerializedData.writeInt32(i2);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                dnc dncVar = this.color;
                if (dncVar == null) {
                    i = (int) (this.id % 7);
                } else {
                    i = dncVar.color;
                }
                outputSerializedData.writeInt32(i);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                dnc dncVar2 = this.color;
                if (dncVar2 == null) {
                    j = 0;
                } else {
                    j = dncVar2.background_emoji_id;
                }
                outputSerializedData.writeInt64(j);
            }
        }
    }

    public static class TL_channel_layer48 extends gtb {
        public static final int constructor = 1260090630;
        private boolean moderator;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.moderator = TLObject.hasFlag(this.flags, 16);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1260090630);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.moderator);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.broadcast);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.verified);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.megagroup);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.restricted);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 2048, this.signatures);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
        }
    }

    public static class TL_channel_layer67 extends gtb {
        public static final int constructor = -1588737454;
        private boolean moderator;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.moderator = TLObject.hasFlag(this.flags, 16);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.min = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1588737454);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.moderator);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.broadcast);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.verified);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.megagroup);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.restricted);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 2048, this.signatures);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 4096, this.min);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
        }
    }

    public static class TL_channel_layer72 extends gtb {
        public static final int constructor = 213142300;
        private TL_channelAdminRights_layer92 admin_rights_layer92;
        private TL_channelBannedRights_layer92 banned_rights_layer92;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.min = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = TLdeserialize;
                this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                TL_channelBannedRights_layer92 TLdeserialize2 = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = TLdeserialize2;
                this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize2);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(213142300);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.broadcast);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 128, this.verified);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 256, this.megagroup);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 512, this.restricted);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 2048, this.signatures);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 4096, this.min);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights_layer92.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_channel_layer77 extends gtb {
        public static final int constructor = 1158377749;
        private TL_channelAdminRights_layer92 admin_rights_layer92;
        private TL_channelBannedRights_layer92 banned_rights_layer92;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.min = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = TLdeserialize;
                this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                TL_channelBannedRights_layer92 TLdeserialize2 = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = TLdeserialize2;
                this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize2);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1158377749);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.left);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.broadcast);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.verified);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 256, this.megagroup);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 512, this.restricted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 2048, this.signatures);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 4096, this.min);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
        }
    }

    public static class TL_channel_layer92 extends gtb {
        public static final int constructor = -930515796;
        private TL_channelAdminRights_layer92 admin_rights_layer92;
        private TL_channelBannedRights_layer92 banned_rights_layer92;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.min = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = TLdeserialize;
                this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                TL_channelBannedRights_layer92 TLdeserialize2 = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = TLdeserialize2;
                this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize2);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-930515796);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.left);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.broadcast);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.verified);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 256, this.megagroup);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 512, this.restricted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 2048, this.signatures);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 4096, this.min);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
        }
    }

    public static class TL_channel_old extends gtb {
        public static final int constructor = 1737397639;
        private boolean explicit_content;
        private boolean moderator;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.moderator = TLObject.hasFlag(this.flags, 16);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.explicit_content = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1737397639);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.moderator);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.broadcast);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.verified);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.megagroup);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.explicit_content);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
        }
    }

    public static class TL_chatBannedRights extends TLObject {
        public static final int constructor = -1626209256;
        public boolean change_info;
        public boolean edit_rank;
        public boolean embed_links;
        public int flags;
        public boolean invite_users;
        public boolean manage_linked_peers;
        public boolean manage_topics;
        public boolean pin_messages;
        public boolean send_audios;
        public boolean send_docs;
        public boolean send_games;
        public boolean send_gifs;
        public boolean send_inline;
        public boolean send_media;
        public boolean send_messages;
        public boolean send_photos;
        public boolean send_plain;
        public boolean send_polls;
        public boolean send_reactions;
        public boolean send_roundvideos;
        public boolean send_stickers;
        public boolean send_videos;
        public boolean send_voices;
        public int until_date;
        public boolean view_messages;

        public static TL_chatBannedRights TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_chatBannedRights tL_chatBannedRights;
            if (-1626209256 != i) {
                tL_chatBannedRights = null;
            } else {
                tL_chatBannedRights = new TL_chatBannedRights();
            }
            return (TL_chatBannedRights) TLObject.TLdeserialize(TL_chatBannedRights.class, tL_chatBannedRights, inputSerializedData, i, z);
        }

        public static TL_chatBannedRights clone(TL_chatBannedRights tL_chatBannedRights) {
            if (tL_chatBannedRights == null) {
                return null;
            }
            SerializedData serializedData = new SerializedData(tL_chatBannedRights.getObjectSize());
            tL_chatBannedRights.serializeToStream(serializedData);
            SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
            return TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof TL_chatBannedRights) || this.flags != ((TL_chatBannedRights) obj).flags) {
                return false;
            }
            return true;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.view_messages = TLObject.hasFlag(readInt32, 1);
            this.send_messages = TLObject.hasFlag(this.flags, 2);
            this.send_media = TLObject.hasFlag(this.flags, 4);
            this.send_stickers = TLObject.hasFlag(this.flags, 8);
            this.send_gifs = TLObject.hasFlag(this.flags, 16);
            this.send_games = TLObject.hasFlag(this.flags, 32);
            this.send_inline = TLObject.hasFlag(this.flags, 64);
            this.embed_links = TLObject.hasFlag(this.flags, 128);
            this.send_polls = TLObject.hasFlag(this.flags, 256);
            this.change_info = TLObject.hasFlag(this.flags, 1024);
            this.invite_users = TLObject.hasFlag(this.flags, 32768);
            this.pin_messages = TLObject.hasFlag(this.flags, 131072);
            this.manage_topics = TLObject.hasFlag(this.flags, 262144);
            this.send_photos = TLObject.hasFlag(this.flags, 524288);
            this.send_videos = TLObject.hasFlag(this.flags, 1048576);
            this.send_roundvideos = TLObject.hasFlag(this.flags, 2097152);
            this.send_audios = TLObject.hasFlag(this.flags, 4194304);
            this.send_voices = TLObject.hasFlag(this.flags, 8388608);
            this.send_docs = TLObject.hasFlag(this.flags, 16777216);
            this.send_plain = TLObject.hasFlag(this.flags, 33554432);
            this.edit_rank = TLObject.hasFlag(this.flags, 67108864);
            this.send_reactions = TLObject.hasFlag(this.flags, 134217728);
            this.manage_linked_peers = TLObject.hasFlag(this.flags, 268435456);
            if (this.send_media) {
                this.send_photos = true;
                this.send_videos = true;
                this.send_roundvideos = true;
                this.send_audios = true;
                this.send_voices = true;
                this.send_docs = true;
            }
            this.until_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1626209256);
            org.telegram.messenger.a.l();
            if (this.send_photos && this.send_videos && this.send_roundvideos && this.send_audios && this.send_voices && this.send_docs) {
                this.send_media = true;
                z = true;
            } else {
                this.send_media = false;
                z = false;
            }
            if (this.send_plain && z && this.send_stickers) {
                this.send_messages = true;
            } else {
                this.send_messages = false;
            }
            int flag = TLObject.setFlag(this.flags, 1, this.view_messages);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.send_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.send_media);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.send_stickers);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.send_gifs);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.send_games);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.send_inline);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.embed_links);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 256, this.send_polls);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1024, this.change_info);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 32768, this.invite_users);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 131072, this.pin_messages);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 262144, this.manage_topics);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 524288, this.send_photos);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, 1048576, this.send_videos);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, 2097152, this.send_roundvideos);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, 4194304, this.send_audios);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, 8388608, this.send_voices);
            this.flags = flag18;
            int flag19 = TLObject.setFlag(flag18, 16777216, this.send_docs);
            this.flags = flag19;
            int flag20 = TLObject.setFlag(flag19, 33554432, this.send_plain);
            this.flags = flag20;
            int flag21 = TLObject.setFlag(flag20, 67108864, this.edit_rank);
            this.flags = flag21;
            int flag22 = TLObject.setFlag(flag21, 134217728, this.send_reactions);
            this.flags = flag22;
            int flag23 = TLObject.setFlag(flag22, 268435456, this.manage_linked_peers);
            this.flags = flag23;
            outputSerializedData.writeInt32(flag23);
            outputSerializedData.writeInt32(this.until_date);
        }
    }

    public static class TL_chatChannelParticipant extends ksb {
        public ChannelParticipant channelParticipant;
    }

    public static class TL_chatParticipants_old extends ssb {
        public static final int constructor = 2017571861;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.chat_id = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participants = Vector.deserialize(inputSerializedData, new une((byte) 6), z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2017571861);
            outputSerializedData.writeInt32((int) this.chat_id);
            outputSerializedData.writeInt32((int) this.admin_id);
            Vector.serialize(outputSerializedData, this.participants);
            outputSerializedData.writeInt32(this.version);
        }
    }

    public static class TL_chatPhoto_layer115 extends xsb {
        public static final int constructor = 1197267925;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1197267925);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_chatPhoto_layer126 extends xsb {
        public static final int constructor = -770990276;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-770990276);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_chatPhoto_layer127 extends xsb {
        public static final int constructor = 1200680453;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stripped_thumb = inputSerializedData.readByteArray(z);
                try {
                    this.strippedBitmap = new BitmapDrawable(sq5.B("b", this.stripped_thumb));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1200680453);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeByteArray(this.stripped_thumb);
            }
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_chatPhoto_layer97 extends xsb {
        public static final int constructor = 1632839530;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1632839530);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_chat_layer131 extends wtb {
        public static final int constructor = 1004149726;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.call_active = TLObject.hasFlag(this.flags, 8388608);
            this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to = c0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.default_banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1004149726);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.deactivated);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 8388608, this.call_active);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 16777216, this.call_not_empty);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.admin_rights.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.default_banned_rights.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_chat_layer92 extends wtb {
        public static final int constructor = -652419756;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to = c0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-652419756);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.deactivated);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_chat_old extends wtb {
        public static final int constructor = 1855757255;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.left = inputSerializedData.readBool(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1855757255);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeBool(this.left);
            outputSerializedData.writeInt32(this.version);
        }
    }

    public static class TL_chat_old2 extends wtb {
        public static final int constructor = 1930607688;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1930607688);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.deactivated);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
        }
    }

    public static class TL_contactLinkContact extends ContactLink_layer101 {
        public static final int constructor = -721239344;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-721239344);
        }
    }

    public static class TL_contactLinkNone extends ContactLink_layer101 {
        public static final int constructor = -17968211;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-17968211);
        }
    }

    public static class TL_contactLinkUnknown extends ContactLink_layer101 {
        public static final int constructor = 1599050311;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1599050311);
        }
    }

    public static class TL_contacts_link_layer101 extends TLObject {
        public static final int constructor = 986597452;
        public ContactLink_layer101 foreign_link;
        public ContactLink_layer101 my_link;
        public s8d user;

        public static TL_contacts_link_layer101 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_contacts_link_layer101 tL_contacts_link_layer101;
            if (986597452 != i) {
                tL_contacts_link_layer101 = null;
            } else {
                tL_contacts_link_layer101 = new TL_contacts_link_layer101();
            }
            return (TL_contacts_link_layer101) TLObject.TLdeserialize(TL_contacts_link_layer101.class, tL_contacts_link_layer101, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.my_link = ContactLink_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.foreign_link = ContactLink_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(986597452);
            this.my_link.serializeToStream(outputSerializedData);
            this.foreign_link.serializeToStream(outputSerializedData);
            this.user.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_decryptedMessage extends DecryptedMessage {
        public static final int constructor = -1848883596;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            boolean z2;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.silent = TLObject.hasFlag(readInt32, 32);
            this.random_id = inputSerializedData.readInt64(z);
            this.ttl = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (!z) {
                    boolean z3 = n21.a;
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, readInt322, z2);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1848883596);
            int flag = TLObject.setFlag(this.flags, 32, this.silent);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to_random_id);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
        }
    }

    public static class TL_decryptedMessageActionAbortKey extends DecryptedMessageAction {
        public static final int constructor = -586814357;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-586814357);
            outputSerializedData.writeInt64(this.exchange_id);
        }
    }

    public static class TL_decryptedMessageActionAcceptKey extends DecryptedMessageAction {
        public static final int constructor = 1877046107;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
            this.g_b = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1877046107);
            outputSerializedData.writeInt64(this.exchange_id);
            outputSerializedData.writeByteArray(this.g_b);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    public static class TL_decryptedMessageActionCommitKey extends DecryptedMessageAction {
        public static final int constructor = -332526693;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-332526693);
            outputSerializedData.writeInt64(this.exchange_id);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    public static class TL_decryptedMessageActionDeleteMessages extends DecryptedMessageAction {
        public static final int constructor = 1700872964;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1700872964);
            Vector.serializeLong(outputSerializedData, this.random_ids);
        }
    }

    public static class TL_decryptedMessageActionFlushHistory extends DecryptedMessageAction {
        public static final int constructor = 1729750108;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1729750108);
        }
    }

    public static class TL_decryptedMessageActionNoop extends DecryptedMessageAction {
        public static final int constructor = -1473258141;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1473258141);
        }
    }

    public static class TL_decryptedMessageActionNotifyLayer extends DecryptedMessageAction {
        public static final int constructor = -217806717;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.layer = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-217806717);
            outputSerializedData.writeInt32(this.layer);
        }
    }

    public static class TL_decryptedMessageActionReadMessages extends DecryptedMessageAction {
        public static final int constructor = 206520510;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(206520510);
            Vector.serializeLong(outputSerializedData, this.random_ids);
        }
    }

    public static class TL_decryptedMessageActionRequestKey extends DecryptedMessageAction {
        public static final int constructor = -204906213;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-204906213);
            outputSerializedData.writeInt64(this.exchange_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    public static class TL_decryptedMessageActionResend extends DecryptedMessageAction {
        public static final int constructor = 1360072880;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.start_seq_no = inputSerializedData.readInt32(z);
            this.end_seq_no = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1360072880);
            outputSerializedData.writeInt32(this.start_seq_no);
            outputSerializedData.writeInt32(this.end_seq_no);
        }
    }

    public static class TL_decryptedMessageActionScreenshotMessages extends DecryptedMessageAction {
        public static final int constructor = -1967000459;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1967000459);
            Vector.serializeLong(outputSerializedData, this.random_ids);
        }
    }

    public static class TL_decryptedMessageActionSetMessageTTL extends DecryptedMessageAction {
        public static final int constructor = -1586283796;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1586283796);
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
    }

    public static class TL_decryptedMessageActionTyping extends DecryptedMessageAction {
        public static final int constructor = -860719551;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.action = uuc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-860719551);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_decryptedMessageLayer extends TLObject {
        public static final int constructor = 467867529;
        public int in_seq_no;
        public int layer;
        public DecryptedMessage message;
        public int out_seq_no;
        public byte[] random_bytes;

        public static TL_decryptedMessageLayer TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_decryptedMessageLayer tL_decryptedMessageLayer;
            if (467867529 != i) {
                tL_decryptedMessageLayer = null;
            } else {
                tL_decryptedMessageLayer = new TL_decryptedMessageLayer();
            }
            return (TL_decryptedMessageLayer) TLObject.TLdeserialize(TL_decryptedMessageLayer.class, tL_decryptedMessageLayer, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_bytes = inputSerializedData.readByteArray(z);
            this.layer = inputSerializedData.readInt32(z);
            this.in_seq_no = inputSerializedData.readInt32(z);
            this.out_seq_no = inputSerializedData.readInt32(z);
            this.message = DecryptedMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(467867529);
            outputSerializedData.writeByteArray(this.random_bytes);
            outputSerializedData.writeInt32(this.layer);
            outputSerializedData.writeInt32(this.in_seq_no);
            outputSerializedData.writeInt32(this.out_seq_no);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_decryptedMessageMediaAudio extends DecryptedMessageMedia {
        public static final int constructor = 1474341323;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1474341323);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_decryptedMessageMediaAudio_layer8 extends TL_decryptedMessageMediaAudio {
        public static final int constructor = 1619031439;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1619031439);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_decryptedMessageMediaContact extends DecryptedMessageMedia {
        public static final int constructor = 1485441687;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.phone_number = inputSerializedData.readString(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.user_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1485441687);
            outputSerializedData.writeString(this.phone_number);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt32((int) this.user_id);
        }
    }

    public static class TL_decryptedMessageMediaDocument extends DecryptedMessageMedia {
        public static final int constructor = 1790809986;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt64(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1790809986);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt64(this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeString(this.caption);
        }
    }

    public static class TL_decryptedMessageMediaDocument_layer101 extends TL_decryptedMessageMediaDocument {
        public static final int constructor = 2063502050;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2063502050);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeString(this.caption);
        }
    }

    public static class TL_decryptedMessageMediaDocument_layer8 extends TL_decryptedMessageMediaDocument {
        public static final int constructor = -1332395189;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1332395189);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_decryptedMessageMediaEmpty extends DecryptedMessageMedia {
        public static final int constructor = 144661578;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(144661578);
        }
    }

    public static class TL_decryptedMessageMediaExternalDocument extends DecryptedMessageMedia {
        public static final int constructor = -90853155;
        public PhotoSize thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(0L, this.id, 0L, inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-90853155);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_decryptedMessageMediaGeoPoint extends DecryptedMessageMedia {
        public static final int constructor = 893913689;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.lat = inputSerializedData.readDouble(z);
            this._long = inputSerializedData.readDouble(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(893913689);
            outputSerializedData.writeDouble(this.lat);
            outputSerializedData.writeDouble(this._long);
        }
    }

    public static class TL_decryptedMessageMediaPhoto extends DecryptedMessageMedia {
        public static final int constructor = -235238024;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-235238024);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            outputSerializedData.writeString(this.caption);
        }
    }

    public static class TL_decryptedMessageMediaPhoto_layer8 extends TL_decryptedMessageMediaPhoto {
        public static final int constructor = 846826124;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(846826124);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_decryptedMessageMediaVenue extends DecryptedMessageMedia {
        public static final int constructor = -1978796689;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.lat = inputSerializedData.readDouble(z);
            this._long = inputSerializedData.readDouble(z);
            this.title = inputSerializedData.readString(z);
            this.address = inputSerializedData.readString(z);
            this.provider = inputSerializedData.readString(z);
            this.venue_id = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1978796689);
            outputSerializedData.writeDouble(this.lat);
            outputSerializedData.writeDouble(this._long);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeString(this.provider);
            outputSerializedData.writeString(this.venue_id);
        }
    }

    public static class TL_decryptedMessageMediaVideo extends DecryptedMessageMedia {
        public static final int constructor = -1760785394;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1760785394);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            outputSerializedData.writeString(this.caption);
        }
    }

    public static class TL_decryptedMessageMediaVideo_layer17 extends TL_decryptedMessageMediaVideo {
        public static final int constructor = 1380598109;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1380598109);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_decryptedMessageMediaVideo_layer8 extends TL_decryptedMessageMediaVideo {
        public static final int constructor = 1290694387;
        public byte[] thumb;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1290694387);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_decryptedMessageMediaWebPage extends DecryptedMessageMedia {
        public static final int constructor = -452652584;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-452652584);
            outputSerializedData.writeString(this.url);
        }
    }

    public static class TL_decryptedMessageService extends DecryptedMessage {
        public static final int constructor = 1930838368;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.action = DecryptedMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1930838368);
            outputSerializedData.writeInt64(this.random_id);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_decryptedMessageService_layer8 extends TL_decryptedMessageService {
        public static final int constructor = -1438109059;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.random_bytes = inputSerializedData.readByteArray(z);
            this.action = DecryptedMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1438109059);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeByteArray(this.random_bytes);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_decryptedMessage_layer17 extends TL_decryptedMessage {
        public static final int constructor = 541931640;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.ttl = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(541931640);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_decryptedMessage_layer45 extends TL_decryptedMessage {
        public static final int constructor = 917541342;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.random_id = inputSerializedData.readInt64(z);
            this.ttl = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(917541342);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to_random_id);
            }
        }
    }

    public static class TL_decryptedMessage_layer8 extends TL_decryptedMessage {
        public static final int constructor = 528568095;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.random_bytes = inputSerializedData.readByteArray(z);
            this.message = inputSerializedData.readString(z);
            this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(528568095);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeByteArray(this.random_bytes);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_document extends Document {
        public static final int constructor = -1881881384;

        public PhotoSize lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            return PhotoSize.TLdeserialize(0L, this.id, 0L, inputSerializedData, i, z);
        }

        public dbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            return uoe.a(0L, this.id, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) {
                    public final TLRPC.TL_document b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b = r2;
                        TLRPC.TL_document tL_document = this.b;
                        switch (b) {
                            case 0:
                                lambda$readParams$0 = tL_document.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.video_thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) {
                    public final TLRPC.TL_document b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b = r2;
                        TLRPC.TL_document tL_document = this.b;
                        switch (b) {
                            case 0:
                                lambda$readParams$0 = tL_document.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1881881384);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt64(this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.video_thumbs);
            }
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_documentAttributeAudio extends jvb {
        public static final int constructor = -1739392570;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.voice = TLObject.hasFlag(readInt32, 1024);
            this.duration = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.performer = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.waveform = inputSerializedData.readByteArray(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1739392570);
            int flag = TLObject.setFlag(this.flags, 1024, this.voice);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.duration);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.performer);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeByteArray(this.waveform);
            }
        }
    }

    public static class TL_documentAttributeAudio_layer45 extends TL_documentAttributeAudio {
        public static final int constructor = -556656416;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.performer = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-556656416);
            outputSerializedData.writeInt32((int) this.duration);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.performer);
        }
    }

    public static class TL_documentAttributeAudio_old extends TL_documentAttributeAudio {
        public static final int constructor = 85215461;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(85215461);
            outputSerializedData.writeInt32((int) this.duration);
        }
    }

    public static class TL_documentAttributeSticker_layer55 extends pvb {
        public static final int constructor = 978674434;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.alt = inputSerializedData.readString(z);
            this.stickerset = q6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(978674434);
            outputSerializedData.writeString(this.alt);
            this.stickerset.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_documentAttributeSticker_old2 extends pvb {
        public static final int constructor = -1723033470;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.alt = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1723033470);
            outputSerializedData.writeString(this.alt);
        }
    }

    public static class TL_documentAttributeVideo_layer159 extends qvb {
        public static final int constructor = 250621158;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.round_message = TLObject.hasFlag(readInt32, 1);
            this.supports_streaming = TLObject.hasFlag(this.flags, 2);
            this.duration = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(250621158);
            int flag = TLObject.setFlag(this.flags, 1, this.round_message);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.supports_streaming);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.duration);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_documentAttributeVideo_layer65 extends qvb {
        public static final int constructor = 1494273227;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1494273227);
            outputSerializedData.writeInt32((int) this.duration);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_documentEmpty extends Document {
        public static final int constructor = 922273905;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(922273905);
            outputSerializedData.writeInt64(this.id);
        }
    }

    public static class TL_documentEncrypted extends Document {
        public static final int constructor = 1431655768;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655768);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_documentEncrypted_old extends TL_document {
        public static final int constructor = 1431655766;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655766);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_document_layer113 extends TL_document {
        public static final int constructor = -1683841855;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.thumbs = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1683841855);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_document_layer142 extends TL_document {
        public static final int constructor = 512177195;

        public PhotoSize lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            return PhotoSize.TLdeserialize(0L, this.id, 0L, inputSerializedData, i, z);
        }

        public dbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            return uoe.a(0L, this.id, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) {
                    public final TLRPC.TL_document_layer142 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b = r2;
                        TLRPC.TL_document_layer142 tL_document_layer142 = this.b;
                        switch (b) {
                            case 0:
                                lambda$readParams$0 = tL_document_layer142.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document_layer142.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.video_thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) {
                    public final TLRPC.TL_document_layer142 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b = r2;
                        TLRPC.TL_document_layer142 tL_document_layer142 = this.b;
                        switch (b) {
                            case 0:
                                lambda$readParams$0 = tL_document_layer142.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document_layer142.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(512177195);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.video_thumbs);
            }
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_document_layer53 extends TL_document {
        public static final int constructor = -106717361;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-106717361);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_document_layer82 extends TL_document {
        public static final int constructor = -2027738169;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2027738169);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(0);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_document_layer92 extends TL_document {
        public static final int constructor = 1498631756;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1498631756);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    public static class TL_document_old extends TL_document {
        public static final int constructor = -1627626714;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1627626714);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_draftMessage_layer165 extends tvb {
        public static final int constructor = -40996577;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.no_webpage = TLObject.hasFlag(readInt32, 2);
            if (TLObject.hasFlag(this.flags, 1)) {
                l5c l5cVar = new l5c();
                l5cVar.flags |= 16;
                l5cVar.reply_to_msg_id = inputSerializedData.readInt32(z);
                this.reply_to = l5cVar;
            }
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            this.date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            int i;
            outputSerializedData.writeInt32(-40996577);
            int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                l5c l5cVar = this.reply_to;
                if (l5cVar instanceof n5c) {
                    i = ((n5c) l5cVar).reply_to_msg_id;
                } else {
                    i = 0;
                }
                outputSerializedData.writeInt32(i);
            }
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            outputSerializedData.writeInt32(this.date);
        }
    }

    public static class TL_emojiStatusUntil_layer197 extends swb {
        public static final int constructor = -97474361;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document_id = inputSerializedData.readInt64(z);
            this.until = inputSerializedData.readInt32(z);
            this.flags |= 1;
        }
    }

    public static class TL_encryptedChat extends EncryptedChat {
        public static final int constructor = 1643173063;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt64(z);
            this.participant_id = inputSerializedData.readInt64(z);
            this.g_a_or_b = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1643173063);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt64(this.admin_id);
            outputSerializedData.writeInt64(this.participant_id);
            outputSerializedData.writeByteArray(this.g_a_or_b);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    public static class TL_encryptedChatDiscarded extends EncryptedChat {
        public static final int constructor = 505183301;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.history_deleted = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(505183301);
            int flag = TLObject.setFlag(this.flags, 1, this.history_deleted);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.id);
        }
    }

    public static class TL_encryptedChatDiscarded_layer122 extends TL_encryptedChatDiscarded {
        public static final int constructor = 332848423;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(332848423);
            outputSerializedData.writeInt32(this.id);
        }
    }

    public static class TL_encryptedChatEmpty extends EncryptedChat {
        public static final int constructor = -1417756512;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1417756512);
            outputSerializedData.writeInt32(this.id);
        }
    }

    public static class TL_encryptedChatRequested extends EncryptedChat {
        public static final int constructor = 1223809356;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt64(z);
            this.participant_id = inputSerializedData.readInt64(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1223809356);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt64(this.admin_id);
            outputSerializedData.writeInt64(this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    public static class TL_encryptedChatRequested_layer115 extends EncryptedChat {
        public static final int constructor = -931638658;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-931638658);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    public static class TL_encryptedChatRequested_layer131 extends TL_encryptedChatRequested {
        public static final int constructor = 1651608194;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1651608194);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    public static class TL_encryptedChatRequested_old extends TL_encryptedChatRequested {
        public static final int constructor = -39213129;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a = inputSerializedData.readByteArray(z);
            this.nonce = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-39213129);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
            outputSerializedData.writeByteArray(this.nonce);
        }
    }

    public static class TL_encryptedChatWaiting extends EncryptedChat {
        public static final int constructor = 1722964307;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt64(z);
            this.participant_id = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1722964307);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt64(this.admin_id);
            outputSerializedData.writeInt64(this.participant_id);
        }
    }

    public static class TL_encryptedChatWaiting_layer131 extends TL_encryptedChatWaiting {
        public static final int constructor = 1006044124;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1006044124);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
        }
    }

    public static class TL_encryptedChat_layer131 extends TL_encryptedChat {
        public static final int constructor = -94974410;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a_or_b = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-94974410);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a_or_b);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    public static class TL_encryptedChat_old extends TL_encryptedChat {
        public static final int constructor = 1711395151;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a_or_b = inputSerializedData.readByteArray(z);
            this.nonce = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1711395151);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a_or_b);
            outputSerializedData.writeByteArray(this.nonce);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    public static class TL_exportedNoPaidMessagesToken_layer232 extends sxb {
        public static final int constructor = -816773698;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.token = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.expires = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-816773698);
            int i = this.flags;
            if (this.url != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.token);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.url);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.expires);
            }
        }
    }

    public static class TL_exportedNoPaidMessagesToken_legacy extends sxb {
        public static final int constructor = -1635682142;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.token = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.url = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1635682142);
            int i = this.flags;
            if (this.url != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.token);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.url);
            }
        }
    }

    public static class TL_fileEncryptedLocation extends FileLocation {
        public static final int constructor = 1431655764;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.dc_id = inputSerializedData.readInt32(z);
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655764);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_fileLocationToBeDeprecated extends FileLocation {
        public static final int constructor = -1132476723;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1132476723);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
        }
    }

    public static class TL_fileLocationUnavailable extends FileLocation {
        public static final int constructor = 2086234950;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2086234950);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
        }
    }

    public static class TL_fileLocation_layer82 extends TL_fileLocation_layer97 {
        public static final int constructor = 1406570614;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.dc_id = inputSerializedData.readInt32(z);
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1406570614);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
        }
    }

    public static class TL_fileLocation_layer97 extends FileLocation {
        public static final int constructor = 152900075;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.dc_id = inputSerializedData.readInt32(z);
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(152900075);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
            outputSerializedData.writeByteArray(this.file_reference);
        }
    }

    public static class TL_forumTopic_layer147 extends gyb {
        public static final int constructor = 1495324380;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.my = TLObject.hasFlag(readInt32, 2);
            this.closed = TLObject.hasFlag(this.flags, 4);
            this.pinned = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.icon_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.icon_emoji_id = inputSerializedData.readInt64(z);
            }
            this.top_message = inputSerializedData.readInt32(z);
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_mentions_count = inputSerializedData.readInt32(z);
            this.unread_reactions_count = inputSerializedData.readInt32(z);
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1495324380);
            int flag = TLObject.setFlag(this.flags, 2, this.my);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.closed);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.pinned);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeInt32(this.icon_color);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.icon_emoji_id);
            }
            outputSerializedData.writeInt32(this.top_message);
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_mentions_count);
            outputSerializedData.writeInt32(this.unread_reactions_count);
            this.from_id.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_forumTopic_layer215 extends gyb {
        public static final int constructor = 1903173033;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.my = TLObject.hasFlag(readInt32, 2);
            this.closed = TLObject.hasFlag(this.flags, 4);
            this.pinned = TLObject.hasFlag(this.flags, 8);
            this.isShort = TLObject.hasFlag(this.flags, 32);
            this.hidden = TLObject.hasFlag(this.flags, 64);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.icon_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.icon_emoji_id = inputSerializedData.readInt64(z);
            }
            this.top_message = inputSerializedData.readInt32(z);
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_mentions_count = inputSerializedData.readInt32(z);
            this.unread_reactions_count = inputSerializedData.readInt32(z);
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.draft = svb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1903173033);
            int flag = TLObject.setFlag(this.flags, 2, this.my);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.closed);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.pinned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.isShort);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 64, this.hidden);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeInt32(this.icon_color);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.icon_emoji_id);
            }
            outputSerializedData.writeInt32(this.top_message);
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_mentions_count);
            outputSerializedData.writeInt32(this.unread_reactions_count);
            this.from_id.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.draft.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_groupCallMessage_layer216 extends vyb implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
        public static final int constructor = -1870862194;
        public static final String constructorName = "groupCallMessage";
        public long random_id;

        public static TL_groupCallMessage_layer216 TLJsonDeserialize(TLJsonParser tLJsonParser) {
            if (TextUtils.equals(tLJsonParser.readString("_"), "groupCallMessage")) {
                try {
                    TL_groupCallMessage_layer216 tL_groupCallMessage_layer216 = new TL_groupCallMessage_layer216();
                    tL_groupCallMessage_layer216.deserializeFromJson(tLJsonParser);
                    return tL_groupCallMessage_layer216;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return null;
                }
            }
            return null;
        }

        @Override
        public void deserializeFromJson(TLJsonParser tLJsonParser) {
            this.random_id = tLJsonParser.readInt64("random_id", 0L);
            TL_textWithEntities tL_textWithEntities = (TL_textWithEntities) tLJsonParser.readObject("message", new vb((byte) 11));
            this.message = tL_textWithEntities;
            Objects.requireNonNull(tL_textWithEntities);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.message = TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToJson(TLJsonBuilder tLJsonBuilder) {
            tLJsonBuilder.writeString("_", "groupCallMessage");
            tLJsonBuilder.writeInt64("random_id", this.random_id);
            tLJsonBuilder.writeObject("message", this.message);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1870862194);
            outputSerializedData.writeInt64(this.random_id);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_groupCall_layer201 extends dzb {
        public static final int constructor = -839330845;
        private long conference_from_call;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.join_muted = TLObject.hasFlag(readInt32, 2);
            this.can_change_join_muted = TLObject.hasFlag(this.flags, 4);
            this.join_date_asc = TLObject.hasFlag(this.flags, 64);
            this.schedule_start_subscribed = TLObject.hasFlag(this.flags, 256);
            this.can_start_video = TLObject.hasFlag(this.flags, 512);
            this.record_video_active = TLObject.hasFlag(this.flags, 2048);
            this.rtmp_stream = TLObject.hasFlag(this.flags, 4096);
            this.listeners_hidden = TLObject.hasFlag(this.flags, 8192);
            this.conference = TLObject.hasFlag(this.flags, 16384);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.participants_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.stream_dc_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.record_start_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.schedule_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.unmuted_video_count = inputSerializedData.readInt32(z);
            }
            this.unmuted_video_limit = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.conference_from_call = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-839330845);
            int flag = TLObject.setFlag(this.flags, 2, this.join_muted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.can_change_join_muted);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.join_date_asc);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 256, this.schedule_start_subscribed);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 512, this.can_start_video);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.record_video_active);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.rtmp_stream);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.listeners_hidden);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 16384, this.conference);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.participants_count);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.stream_dc_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.record_start_date);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.unmuted_video_count);
            }
            outputSerializedData.writeInt32(this.unmuted_video_limit);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt64(this.conference_from_call);
            }
        }
    }

    public static class TL_groupCall_layer201_2 extends dzb {
        public static final int constructor = -711498484;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.join_muted = TLObject.hasFlag(readInt32, 2);
            this.can_change_join_muted = TLObject.hasFlag(this.flags, 4);
            this.join_date_asc = TLObject.hasFlag(this.flags, 64);
            this.schedule_start_subscribed = TLObject.hasFlag(this.flags, 256);
            this.can_start_video = TLObject.hasFlag(this.flags, 512);
            this.record_video_active = TLObject.hasFlag(this.flags, 2048);
            this.rtmp_stream = TLObject.hasFlag(this.flags, 4096);
            this.listeners_hidden = TLObject.hasFlag(this.flags, 8192);
            this.conference = TLObject.hasFlag(this.flags, 16384);
            this.creator = TLObject.hasFlag(this.flags, 32768);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.participants_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.stream_dc_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.record_start_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.schedule_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.unmuted_video_count = inputSerializedData.readInt32(z);
            }
            this.unmuted_video_limit = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.invite_link = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-711498484);
            int flag = TLObject.setFlag(this.flags, 2, this.join_muted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.can_change_join_muted);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.join_date_asc);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 256, this.schedule_start_subscribed);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 512, this.can_start_video);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.record_video_active);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.rtmp_stream);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.listeners_hidden);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 16384, this.conference);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 32768, this.creator);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.participants_count);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.stream_dc_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.record_start_date);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.unmuted_video_count);
            }
            outputSerializedData.writeInt32(this.unmuted_video_limit);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.invite_link);
            }
        }
    }

    public static class TL_help_premiumPromo_layer140 extends hkd {
        public static final int constructor = -533328101;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.status_text = inputSerializedData.readString(z);
            this.status_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            this.video_sections = Vector.deserializeString(inputSerializedData, z);
            this.videos = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
            this.currency = inputSerializedData.readString(z);
            this.monthly_amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-533328101);
            outputSerializedData.writeString(this.status_text);
            Vector.serialize(outputSerializedData, this.status_entities);
            Vector.serializeString(outputSerializedData, this.video_sections);
            Vector.serialize(outputSerializedData, this.videos);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.monthly_amount);
        }
    }

    public static class TL_help_premiumPromo_layer144 extends hkd {
        public static final int constructor = -1974518743;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.status_text = inputSerializedData.readString(z);
            this.status_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            this.video_sections = Vector.deserializeString(inputSerializedData, z);
            this.videos = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
            this.currency = inputSerializedData.readString(z);
            this.monthly_amount = inputSerializedData.readInt64(z);
            this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1974518743);
            outputSerializedData.writeString(this.status_text);
            Vector.serialize(outputSerializedData, this.status_entities);
            Vector.serializeString(outputSerializedData, this.video_sections);
            Vector.serialize(outputSerializedData, this.videos);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.monthly_amount);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_inputMessagesFilterPhotoVideoDocuments extends qic {
        public static final int constructor = -648121413;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-648121413);
        }
    }

    public static class TL_messageActionCreatedBroadcastList extends gac {
        public static final int constructor = 1431655767;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655767);
        }
    }

    public static class TL_messageActionGiftCode_layer167 extends mbc {
        public static final int constructor = -758129906;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_giveaway = TLObject.hasFlag(readInt32, 1);
            this.unclaimed = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.days = inputSerializedData.readInt32(z) * 30;
            this.slug = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-758129906);
            int flag = TLObject.setFlag(this.flags, 1, this.via_giveaway);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.unclaimed);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(Math.round(this.days / 30.0f));
            outputSerializedData.writeString(this.slug);
        }
    }

    public static class TL_messageActionGiftCode_layer189 extends mbc {
        public static final int constructor = 1737240073;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_giveaway = TLObject.hasFlag(readInt32, 1);
            this.unclaimed = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.days = inputSerializedData.readInt32(z) * 30;
            this.slug = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.currency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.cryptoCurrency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.cryptoAmount = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1737240073);
            int flag = TLObject.setFlag(this.flags, 1, this.via_giveaway);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.unclaimed);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(Math.round(this.days / 30.0f));
            outputSerializedData.writeString(this.slug);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.currency);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.amount);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.cryptoCurrency);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.cryptoAmount);
            }
        }
    }

    public static class TL_messageActionLoginUnknownLocation extends gac {
        public static final int constructor = 1431655925;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.title = inputSerializedData.readString(z);
            this.address = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655925);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.address);
        }
    }

    public static class TL_messageActionPhoneNumberRequest extends gac {
        public static final int constructor = 29007925;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(29007925);
        }
    }

    public static class TL_messageActionStarGift_layer211 extends hdc {
        public static final int constructor = 1192749220;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.name_hidden = TLObject.hasFlag(readInt32, 1);
            this.saved = TLObject.hasFlag(this.flags, 4);
            this.converted = TLObject.hasFlag(this.flags, 8);
            this.upgraded = TLObject.hasFlag(this.flags, 32);
            this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
            this.refunded = TLObject.hasFlag(this.flags, 512);
            this.prepaid_upgrade = TLObject.hasFlag(this.flags, 8192);
            this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.message = TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.convert_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.upgrade_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.saved_id = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1192749220);
            int flag = TLObject.setFlag(this.flags, 1, this.name_hidden);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.saved);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.converted);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.upgraded);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.can_upgrade);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 512, this.refunded);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 8192, this.prepaid_upgrade);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            this.gift.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.message.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.convert_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.upgrade_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.peer.serializeToStream(outputSerializedData);
                outputSerializedData.writeInt64(this.saved_id);
            }
        }
    }

    public static class TL_messageActionTTLChange extends gac {
        public static final int constructor = 1431655762;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ttl = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655762);
            outputSerializedData.writeInt32(this.ttl);
        }
    }

    public static class TL_messageActionUserJoined extends gac {
        public static final int constructor = 1431655760;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655760);
        }
    }

    public static class TL_messageActionUserUpdatedPhoto extends gac {
        public static final int constructor = 1431655761;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.newUserPhoto = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655761);
            this.newUserPhoto.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_messageEncryptedAction extends gac {
        public static final int constructor = 1431655927;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.encryptedAction = DecryptedMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655927);
            this.encryptedAction.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_messageEntityBlockquote_layer180 extends iec {
        public static final int constructor = 34469328;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.offset = inputSerializedData.readInt32(z);
            this.length = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(34469328);
            outputSerializedData.writeInt32(this.offset);
            outputSerializedData.writeInt32(this.length);
        }
    }

    public static class TL_messageEntityMentionName_layer131 extends wec {
        public static final int constructor = 892193368;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.offset = inputSerializedData.readInt32(z);
            this.length = inputSerializedData.readInt32(z);
            this.user_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(892193368);
            outputSerializedData.writeInt32(this.offset);
            outputSerializedData.writeInt32(this.length);
            outputSerializedData.writeInt32((int) this.user_id);
        }
    }

    public static class TL_messageForwarded_old extends TL_messageForwarded_old2 {
        public static final int constructor = 99903492;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.fwd_from = tLObject;
            tLObject.from_id = new TLObject();
            this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
            jfc jfcVar = this.fwd_from;
            jfcVar.flags |= 1;
            jfcVar.date = inputSerializedData.readInt32(z);
            ?? tLObject2 = new TLObject();
            this.from_id = tLObject2;
            tLObject2.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 772;
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(99903492);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
            outputSerializedData.writeInt32(this.fwd_from.date);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.out);
            outputSerializedData.writeBool(this.unread);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_messageForwarded_old2 extends fac {
        public static final int constructor = -1553471722;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.fwd_from = tLObject;
            tLObject.from_id = new TLObject();
            this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
            jfc jfcVar = this.fwd_from;
            jfcVar.flags |= 1;
            jfcVar.date = inputSerializedData.readInt32(z);
            ?? tLObject2 = new TLObject();
            this.from_id = tLObject2;
            tLObject2.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            this.flags |= 772;
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1553471722);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
            outputSerializedData.writeInt32(this.fwd_from.date);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_messageFwdHeader_layer112 extends kfc {
        public static final int constructor = -332168592;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.from_name = inputSerializedData.readString(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                ?? tLObject2 = new TLObject();
                this.from_id = tLObject2;
                tLObject2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-332168592);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.from_name);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.saved_from_msg_id);
            }
        }
    }

    public static class TL_messageFwdHeader_layer118 extends kfc {
        public static final int constructor = 893020267;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.from_name = inputSerializedData.readString(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                ?? tLObject2 = new TLObject();
                this.from_id = tLObject2;
                tLObject2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.psa_type = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(893020267);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.from_name);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.saved_from_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.psa_type);
            }
        }
    }

    public static class TL_messageFwdHeader_layer68 extends kfc {
        public static final int constructor = -947462709;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                ?? tLObject2 = new TLObject();
                this.from_id = tLObject2;
                tLObject2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-947462709);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
        }
    }

    public static class TL_messageFwdHeader_layer72 extends kfc {
        public static final int constructor = -85986132;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                ?? tLObject2 = new TLObject();
                this.from_id = tLObject2;
                tLObject2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-85986132);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
        }
    }

    public static class TL_messageFwdHeader_layer96 extends kfc {
        public static final int constructor = 1436466797;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                ?? tLObject2 = new TLObject();
                this.from_id = tLObject2;
                tLObject2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1436466797);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.saved_from_msg_id);
            }
        }
    }

    public static class TL_messageMediaAudio_layer45 extends rfc {
        public static final int constructor = -961117440;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            Document tL_document;
            Audio TLdeserialize = Audio.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLdeserialize == null) {
                return;
            }
            if (TLdeserialize instanceof TL_audioEncrypted) {
                tL_document = new TL_documentEncrypted();
                tL_document.key = TLdeserialize.key;
                tL_document.iv = TLdeserialize.iv;
            } else {
                tL_document = new TL_document();
            }
            tL_document.file_reference = new byte[0];
            tL_document.id = TLdeserialize.id;
            tL_document.access_hash = TLdeserialize.access_hash;
            tL_document.date = TLdeserialize.date;
            String str = TLdeserialize.mime_type;
            if (str == null) {
                str = "audio/ogg";
            }
            tL_document.mime_type = str;
            tL_document.size = TLdeserialize.size;
            TL_photoSizeEmpty tL_photoSizeEmpty = new TL_photoSizeEmpty();
            tL_photoSizeEmpty.type = "s";
            tL_document.thumbs.add(tL_photoSizeEmpty);
            tL_document.dc_id = TLdeserialize.dc_id;
            TL_documentAttributeAudio tL_documentAttributeAudio = new TL_documentAttributeAudio();
            tL_documentAttributeAudio.duration = TLdeserialize.duration;
            tL_documentAttributeAudio.voice = true;
            tL_document.attributes.add(tL_documentAttributeAudio);
            this.flags = 3;
            this.document = tL_document;
            this.captionLegacy = "";
        }
    }

    public static class TL_messageMediaDocument_layer197_2 extends rfc {
        public static final int constructor = -608307692;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.nopremium = TLObject.hasFlag(readInt32, 8);
            this.spoiler = TLObject.hasFlag(this.flags, 16);
            this.video = TLObject.hasFlag(this.flags, 64);
            this.round = TLObject.hasFlag(this.flags, 128);
            this.voice = TLObject.hasFlag(this.flags, 256);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.alt_documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.video_cover = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-608307692);
            int flag = TLObject.setFlag(this.flags, 8, this.nopremium);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.spoiler);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.video);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.round);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 256, this.voice);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                Vector.serialize(outputSerializedData, this.alt_documents);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.video_cover.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.ttl_seconds);
            }
        }
    }

    public static class TL_messageMediaDocument_layer68 extends rfc {
        public static final int constructor = -203411800;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.captionLegacy = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-203411800);
            this.document.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.captionLegacy);
        }
    }

    public static class TL_messageMediaDocument_layer74 extends rfc {
        public static final int constructor = 2084836563;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            } else {
                this.document = new TL_documentEmpty();
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.captionLegacy = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2084836563);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.captionLegacy);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.ttl_seconds);
            }
        }
    }

    public static class TL_messageMediaDocument_old extends rfc {
        public static final int constructor = 802824708;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(802824708);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_messageMediaInvoice extends mfc {
        public static final int constructor = -156940077;
        public ocd webPhoto;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.shipping_address_requested = TLObject.hasFlag(readInt32, 2);
            this.test = TLObject.hasFlag(this.flags, 8);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.webPhoto = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.receipt_msg_id = inputSerializedData.readInt32(z);
            }
            this.currency = inputSerializedData.readString(z);
            this.total_amount = inputSerializedData.readInt64(z);
            this.start_param = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.extended_media.clear();
                this.extended_media.add(gfc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-156940077);
            int flag = TLObject.setFlag(this.flags, 2, this.shipping_address_requested);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 8, this.test);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.webPhoto.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.receipt_msg_id);
            }
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.total_amount);
            outputSerializedData.writeString(this.start_param);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.extended_media.get(0).serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_messageMediaInvoice_layer145 extends TL_messageMediaInvoice {
        public static final int constructor = -2074799289;
        public ocd photo;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.shipping_address_requested = TLObject.hasFlag(readInt32, 2);
            this.test = TLObject.hasFlag(this.flags, 8);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.photo = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.receipt_msg_id = inputSerializedData.readInt32(z);
            }
            this.currency = inputSerializedData.readString(z);
            this.total_amount = inputSerializedData.readInt64(z);
            this.start_param = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2074799289);
            int flag = TLObject.setFlag(this.flags, 2, this.shipping_address_requested);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 8, this.test);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.receipt_msg_id);
            }
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.total_amount);
            outputSerializedData.writeString(this.start_param);
        }
    }

    public static class TL_messageMediaPhoto_layer68 extends fgc {
        public static final int constructor = 1032643901;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.captionLegacy = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1032643901);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.captionLegacy);
        }
    }

    public static class TL_messageMediaPhoto_layer74 extends fgc {
        public static final int constructor = -1256047857;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            } else {
                this.photo = new TL_photoEmpty();
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.captionLegacy = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1256047857);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.captionLegacy);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.ttl_seconds);
            }
        }
    }

    public static class TL_messageMediaPhoto_old extends fgc {
        public static final int constructor = -926655958;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-926655958);
            this.photo.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_messageMediaStory_layer162 extends mfc {
        public static final int constructor = -877523576;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_mention = TLObject.hasFlag(readInt32, 2);
            this.user_id = inputSerializedData.readInt64(z);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = this.user_id;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            e0d e0dVar = this.storyItem;
            int i = this.flags;
            if (e0dVar != null) {
                this.flags = i | 1;
            } else {
                this.flags = i & (-2);
            }
            outputSerializedData.writeInt32(-877523576);
            int flag = TLObject.setFlag(this.flags, 2, this.via_mention);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.storyItem.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_messageMediaUnsupported_old extends lgc {
        public static final int constructor = 694364726;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(694364726);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    public static class TL_messageMediaVenue_layer71 extends mfc {
        public static final int constructor = 2031269663;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.title = inputSerializedData.readString(z);
            this.address = inputSerializedData.readString(z);
            this.provider = inputSerializedData.readString(z);
            this.venue_id = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2031269663);
            this.geo.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeString(this.provider);
            outputSerializedData.writeString(this.venue_id);
        }
    }

    public static class TL_messageMediaVideo_layer45 extends rfc {
        public static final int constructor = 1540298357;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            lvd.c(this, Video.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z), inputSerializedData.readString(z));
        }
    }

    public static class TL_messageMediaVideo_old extends rfc {
        public static final int constructor = -1563278704;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            lvd.c(this, Video.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z), "");
        }
    }

    public static class TL_messageMediaWidget_layer233 extends qgc {
        public static final int constructor = -1473134793;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.is_copy = TLObject.hasFlag(readInt32, 1);
            this.can_query = TLObject.hasFlag(this.flags, 2);
            this.background_query = TLObject.hasFlag(this.flags, 4);
            this.width = inputSerializedData.readInt32(z);
            this.height = inputSerializedData.readInt32(z);
            this.payload = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.public_data = new String(inputSerializedData.readByteArray(z), StandardCharsets.UTF_8);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.chat_data = new String(inputSerializedData.readByteArray(z), StandardCharsets.UTF_8);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.widget_id = inputSerializedData.readInt64(z);
            }
        }
    }

    public static class TL_messageMediaWidget_old extends qgc {
        public static final int constructor = -1209173235;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.width = inputSerializedData.readInt32(z);
            this.height = inputSerializedData.readInt32(z);
            this.payload = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1209173235);
            outputSerializedData.writeInt32(this.width);
            outputSerializedData.writeInt32(this.height);
            outputSerializedData.writeByteArray(this.payload);
        }
    }

    public static class TL_messagePeerReaction_layer137 extends rgc {
        public static final int constructor = -1826077446;
        public long user_id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt64(z);
            ?? tLObject = new TLObject();
            this.reaction = tLObject;
            tLObject.emoticon = inputSerializedData.readString(z);
            ?? tLObject2 = new TLObject();
            this.peer_id = tLObject2;
            tLObject2.user_id = this.user_id;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1826077446);
            outputSerializedData.writeInt64(this.user_id);
            qqc qqcVar = this.reaction;
            if (qqcVar instanceof vqc) {
                outputSerializedData.writeString(((vqc) qqcVar).emoticon);
            } else {
                outputSerializedData.writeString("");
            }
        }
    }

    public static class TL_messageReactions_layer137 extends ahc {
        public static final int constructor = -1199954735;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.min = TLObject.hasFlag(readInt32, 1);
            this.results = Vector.deserialize(inputSerializedData, new une((byte) 11), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1199954735);
            int flag = TLObject.setFlag(this.flags, 1, this.min);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.results);
        }
    }

    public static class TL_messageReactor_old extends ehc {
        public static final int constructor = -285158328;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.top = TLObject.hasFlag(readInt32, 1);
            this.my = TLObject.hasFlag(this.flags, 2);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.count = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-285158328);
            int flag = TLObject.setFlag(this.flags, 1, this.top);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.my);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.count);
        }
    }

    public static class TL_messageReplyHeader_layer165_2 extends jhc {
        public static final int constructor = 1029445267;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
            this.forum_topic = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.reply_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.reply_to_top_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.quote_text = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.quote_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1029445267);
            int flag = TLObject.setFlag(this.flags, 4, this.reply_to_scheduled);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 8, this.forum_topic);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.reply_to_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to_peer_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.reply_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.reply_to_top_id);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.quote_text);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.quote_entities);
            }
        }
    }

    public static class TL_messageService_old extends whc {
        public static final int constructor = -1618124613;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 256;
            this.date = inputSerializedData.readInt32(z);
            this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1618124613);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.out);
            outputSerializedData.writeBool(this.unread);
            outputSerializedData.writeInt32(this.date);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_messageService_old2 extends whc {
        public static final int constructor = 495384334;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.flags |= 256;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(495384334);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_message_layer104 extends thc {
        public static final int constructor = 1157215293;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, 8192);
            this.post = TLObject.hasFlag(this.flags, 16384);
            this.from_scheduled = TLObject.hasFlag(this.flags, 262144);
            this.legacy = TLObject.hasFlag(this.flags, 524288);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1157215293);
            int flag = TLObject.setFlag(this.flags, 2, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8192, this.silent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.post);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 262144, this.from_scheduled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 524288, this.legacy);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_layer117 extends thc {
        public static final int constructor = 1160515173;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, 8192);
            this.post = TLObject.hasFlag(this.flags, 16384);
            this.from_scheduled = TLObject.hasFlag(this.flags, 262144);
            this.legacy = TLObject.hasFlag(this.flags, 524288);
            this.edit_hide = TLObject.hasFlag(this.flags, 2097152);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une((byte) 4), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1160515173);
            int flag = TLObject.setFlag(this.flags, 2, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8192, this.silent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.post);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 262144, this.from_scheduled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 524288, this.legacy);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 2097152, this.edit_hide);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                Vector.serialize(outputSerializedData, this.restriction_reason);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_layer47 extends thc {
        public static final int constructor = -913120932;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = new TLObject();
                bnc a2 = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (a2 != null) {
                    jfc jfcVar = this.fwd_from;
                    jfcVar.from_id = a2;
                    jfcVar.flags |= 1;
                }
                this.fwd_from.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new mfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-913120932);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                bnc bncVar = this.fwd_from.from_id;
                if (bncVar != null) {
                    bncVar.serializeToStream(outputSerializedData);
                }
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_layer68 extends thc {
        public static final int constructor = -1063525281;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, 8192);
            this.post = TLObject.hasFlag(this.flags, 16384);
            this.with_my_score = TLObject.hasFlag(this.flags, 1073741824);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new mfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1063525281);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 8192, this.silent);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 16384, this.post);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 1073741824, this.with_my_score);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_layer72 extends thc {
        public static final int constructor = -1864508399;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, 8192);
            this.post = TLObject.hasFlag(this.flags, 16384);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.post_author = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1864508399);
            int flag = TLObject.setFlag(this.flags, 2, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8192, this.silent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.post);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.post_author);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old extends thc {
        public static final int constructor = 585853626;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 768;
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(585853626);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.out);
            outputSerializedData.writeBool(this.unread);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old2 extends thc {
        public static final int constructor = 1450613171;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1450613171);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old3 extends thc {
        public static final int constructor = -1481959023;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                ?? tLObject2 = new TLObject();
                this.fwd_from = tLObject2;
                tLObject2.from_id = new TLObject();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1481959023);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old4 extends thc {
        public static final int constructor = -1023016155;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                ?? tLObject2 = new TLObject();
                this.fwd_from = tLObject2;
                tLObject2.from_id = new TLObject();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1023016155);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old5 extends thc {
        public static final int constructor = -260565816;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                ?? tLObject2 = new TLObject();
                this.fwd_from = tLObject2;
                tLObject2.from_id = new TLObject();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-260565816);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old6 extends thc {
        public static final int constructor = 736885382;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 256;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                ?? tLObject2 = new TLObject();
                this.fwd_from = tLObject2;
                tLObject2.from_id = new TLObject();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new mfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(736885382);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_old7 extends thc {
        public static final int constructor = 1537633299;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                ?? tLObject = new TLObject();
                this.from_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt32(z);
            }
            bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = new TLObject();
                bnc a2 = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (a2 != null) {
                    jfc jfcVar = this.fwd_from;
                    jfcVar.from_id = a2;
                    jfcVar.flags |= 1;
                }
                this.fwd_from.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.flags |= 16;
                ihcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new mfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1537633299);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                bnc bncVar = this.fwd_from.from_id;
                if (bncVar != null) {
                    bncVar.serializeToStream(outputSerializedData);
                }
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_secret extends thc {
        public static final int constructor = 1431655930;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655930);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.entities);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to.reply_to_random_id);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_secret_layer72 extends thc {
        public static final int constructor = 1431655929;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                ihc ihcVar = new ihc();
                this.reply_to = ihcVar;
                ihcVar.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655929);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.entities);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to.reply_to_random_id);
            }
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_message_secret_old extends TL_message_secret {
        public static final int constructor = 1431655928;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.from_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            d0f.i(this.message, this.entities);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655928);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            kvd.c(this, outputSerializedData);
        }
    }

    public static class TL_messages_getStatsURL extends TLMethod<ozc> {
        public static final int constructor = -2127811866;
        public boolean dark;
        public int flags;
        public String params;
        public h4c peer;

        @Override
        public ozc deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tLObject;
            if (1202287072 != i) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            return (ozc) TLObject.TLdeserialize("statsURL", tLObject, inputSerializedData, i, z);
        }

        @Override
        public String getName() {
            return "messages.getStatsURL";
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2127811866);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.params);
        }
    }

    public static class TL_messages_messageEmpty extends TLObject {
        public static final int constructor = 1062078024;

        public static TL_messages_messageEmpty TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_messages_messageEmpty tL_messages_messageEmpty;
            if (1062078024 != i) {
                tL_messages_messageEmpty = null;
            } else {
                tL_messages_messageEmpty = new TL_messages_messageEmpty();
            }
            return (TL_messages_messageEmpty) TLObject.TLdeserialize(TL_messages_messageEmpty.class, tL_messages_messageEmpty, inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1062078024);
        }
    }

    public static class TL_messages_webViewResult extends TLObject {
        public static final int constructor = -1428220517;
        public pmb result;
        public ArrayList<s8d> users = new ArrayList<>();

        public static TL_messages_webViewResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_messages_webViewResult tL_messages_webViewResult;
            if (-1428220517 != i) {
                tL_messages_webViewResult = null;
            } else {
                tL_messages_webViewResult = new TL_messages_webViewResult();
            }
            return (TL_messages_webViewResult) TLObject.TLdeserialize(TL_messages_webViewResult.class, tL_messages_webViewResult, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.result = pmb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1428220517);
            this.result.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_payments_giveawayInfoResults_layer186 extends gqd {
        public static final int constructor = 13456752;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.winner = TLObject.hasFlag(readInt32, 1);
            this.refunded = TLObject.hasFlag(this.flags, 2);
            this.start_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.gift_code_slug = inputSerializedData.readString(z);
            }
            this.finish_date = inputSerializedData.readInt32(z);
            this.winners_count = inputSerializedData.readInt32(z);
            this.activated_count = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(13456752);
            int flag = TLObject.setFlag(this.flags, 1, this.winner);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.refunded);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.start_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.gift_code_slug);
            }
            outputSerializedData.writeInt32(this.finish_date);
            outputSerializedData.writeInt32(this.winners_count);
            outputSerializedData.writeInt32(this.activated_count);
        }
    }

    public static class TL_peerNotifySettingsEmpty_layer77 extends knc {
        public static final int constructor = 1889961234;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1889961234);
        }
    }

    public static class TL_peerNotifySettings_layer77 extends lnc {
        public static final int constructor = -1697798976;
        private String sound;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.show_previews = TLObject.hasFlag(readInt32, 1);
            this.silent = TLObject.hasFlag(this.flags, 2);
            this.mute_until = inputSerializedData.readInt32(z);
            this.sound = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1697798976);
            int flag = TLObject.setFlag(this.flags, 1, this.show_previews);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.silent);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.mute_until);
            outputSerializedData.writeString(this.sound);
        }
    }

    public static class TL_photo extends Photo {
        public static final int constructor = -82216347;

        public PhotoSize lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            return PhotoSize.TLdeserialize(this.id, 0L, 0L, inputSerializedData, i, z);
        }

        public dbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            return uoe.a(this.id, 0L, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) {
                public final TLRPC.TL_photo b;

                {
                    this.b = this;
                }

                @Override
                public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                    TLRPC.PhotoSize lambda$readParams$0;
                    dbd lambda$readParams$1;
                    byte b = r2;
                    TLRPC.TL_photo tL_photo = this.b;
                    switch (b) {
                        case 0:
                            lambda$readParams$0 = tL_photo.lambda$readParams$0(inputSerializedData2, i, z2);
                            return lambda$readParams$0;
                        default:
                            lambda$readParams$1 = tL_photo.lambda$readParams$1(inputSerializedData2, i, z2);
                            return lambda$readParams$1;
                    }
                }
            }, z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.video_sizes = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) {
                    public final TLRPC.TL_photo b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b = r2;
                        TLRPC.TL_photo tL_photo = this.b;
                        switch (b) {
                            case 0:
                                lambda$readParams$0 = tL_photo.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_photo.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-82216347);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.video_sizes);
            }
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_photoCachedSize extends PhotoSize {
        public static final int constructor = 35527382;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(35527382);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    public static class TL_photoCachedSize_layer127 extends TL_photoCachedSize {
        public static final int constructor = -374917894;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-374917894);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    public static class TL_photoEmpty extends Photo {
        public static final int constructor = 590459437;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(590459437);
            outputSerializedData.writeInt64(this.id);
        }
    }

    public static class TL_photoPathSize extends PhotoSize {
        public static final int constructor = -668906175;
        public Path svgPath;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            byte[] readByteArray = inputSerializedData.readByteArray(z);
            this.bytes = readByteArray;
            this.h = 512;
            this.w = 512;
            this.svgPath = jjb.b(jjb.a(readByteArray));
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-668906175);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    public static class TL_photoSize extends PhotoSize {
        public static final int constructor = 1976012384;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1976012384);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    public static class TL_photoSizeEmpty extends PhotoSize {
        public static final int constructor = 236446268;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(236446268);
            outputSerializedData.writeString(this.type);
        }
    }

    public static class TL_photoSizeProgressive extends PhotoSize {
        public static final int constructor = -96535659;
        public ArrayList<Integer> sizes = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
            this.sizes = deserializeInt;
            if (!deserializeInt.isEmpty()) {
                this.size = ((Integer) c50.g(1, this.sizes)).intValue();
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-96535659);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            Vector.serializeInt(outputSerializedData, this.sizes);
        }
    }

    public static class TL_photoSizeProgressive_layer127 extends TL_photoSizeProgressive {
        public static final int constructor = 1520986705;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
            this.sizes = deserializeInt;
            if (!deserializeInt.isEmpty()) {
                this.size = ((Integer) c50.g(1, this.sizes)).intValue();
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1520986705);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            Vector.serializeInt(outputSerializedData, this.sizes);
        }
    }

    public static class TL_photoSize_layer127 extends TL_photoSize {
        public static final int constructor = 2009052699;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2009052699);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    public static class TL_photoStrippedSize extends PhotoSize {
        public static final int constructor = -525288402;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.bytes = inputSerializedData.readByteArray(z);
            this.h = 50;
            this.w = 50;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-525288402);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    public static class TL_photo_layer115 extends TL_photo {
        public static final int constructor = -797637467;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-797637467);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_photo_layer55 extends TL_photo {
        public static final int constructor = -840088834;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-840088834);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    public static class TL_photo_layer82 extends TL_photo {
        public static final int constructor = -1836524247;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1836524247);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    public static class TL_photo_layer97 extends TL_photo {
        public static final int constructor = -1673036328;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1673036328);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    public static class TL_photo_old extends TL_photo {
        public static final int constructor = 582313809;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(582313809);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            this.geo.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    public static class TL_photo_old2 extends TL_photo {
        public static final int constructor = -1014792074;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1014792074);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            this.geo.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    public static class TL_pollAnswerVoters_layer223 extends voc {
        public static final int constructor = 997055186;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.chosen = TLObject.hasFlag(readInt32, 1);
            this.correct = TLObject.hasFlag(this.flags, 2);
            this.option = inputSerializedData.readByteArray(z);
            this.voters = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(997055186);
            int flag = TLObject.setFlag(this.flags, 1, this.chosen);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.correct);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeByteArray(this.option);
            outputSerializedData.writeInt32(this.voters);
        }
    }

    public static class TL_poll_layer223 extends hpc {
        public static final int constructor = 1484026161;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.closed = TLObject.hasFlag(readInt32, 1);
            this.public_voters = TLObject.hasFlag(this.flags, 2);
            this.multiple_choice = TLObject.hasFlag(this.flags, 4);
            this.open_answers = TLObject.hasFlag(this.flags, 64);
            this.revoting_disabled = TLObject.hasFlag(this.flags, 128);
            this.shuffle_answers = TLObject.hasFlag(this.flags, 256);
            this.hide_results_until_close = TLObject.hasFlag(this.flags, 512);
            this.quiz = TLObject.hasFlag(this.flags, 8);
            this.question = TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.answers = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.close_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.close_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1484026161);
            outputSerializedData.writeInt64(this.id);
            int flag = TLObject.setFlag(this.flags, 1, this.closed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.public_voters);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.multiple_choice);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.quiz);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 64, this.open_answers);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.revoting_disabled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.shuffle_answers);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.hide_results_until_close);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            this.question.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.answers);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.close_period);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.close_date);
            }
        }
    }

    public static class TL_poll_toDelete extends hpc {
        public static final int constructor = -1351325818;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.closed = TLObject.hasFlag(readInt32, 1);
            this.public_voters = TLObject.hasFlag(this.flags, 2);
            this.multiple_choice = TLObject.hasFlag(this.flags, 4);
            this.quiz = TLObject.hasFlag(this.flags, 8);
            TL_textWithEntities tL_textWithEntities = new TL_textWithEntities();
            this.question = tL_textWithEntities;
            tL_textWithEntities.text = inputSerializedData.readString(z);
            this.answers = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.close_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            String str;
            outputSerializedData.writeInt32(-1351325818);
            outputSerializedData.writeInt64(this.id);
            int flag = TLObject.setFlag(this.flags, 1, this.closed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.public_voters);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.multiple_choice);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.quiz);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            TL_textWithEntities tL_textWithEntities = this.question;
            if (tL_textWithEntities == null) {
                str = "";
            } else {
                str = tL_textWithEntities.text;
            }
            outputSerializedData.writeString(str);
            Vector.serialize(outputSerializedData, this.answers);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.close_date);
            }
        }
    }

    public static class TL_premiumGiftOption extends TLObject {
        public static final int constructor = 2042649079;
        public long amount;
        public String bot_url;
        public String currency;
        public int flags;
        public int months;
        public String store_product;

        public static TL_premiumGiftOption TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_premiumGiftOption_layer199;
            if (i != 1958953753) {
                if (i != 2042649079) {
                    tL_premiumGiftOption_layer199 = null;
                } else {
                    tL_premiumGiftOption_layer199 = new TL_premiumGiftOption();
                }
            } else {
                tL_premiumGiftOption_layer199 = new TL_premiumGiftOption_layer199();
            }
            return (TL_premiumGiftOption) TLObject.TLdeserialize(TL_premiumGiftOption.class, tL_premiumGiftOption_layer199, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.months = inputSerializedData.readInt32(z);
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bot_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.store_product = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2042649079);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.months);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.amount);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.bot_url);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.store_product);
            }
        }
    }

    public static class TL_premiumGiftOption_layer199 extends TL_premiumGiftOption {
        public static final int constructor = 1958953753;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.months = inputSerializedData.readInt32(z);
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            this.bot_url = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.store_product = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1958953753);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.months);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeString(this.bot_url);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.store_product);
            }
        }
    }

    public static class TL_reactionCount_layer144 extends sqc {
        public static final int constructor = 1873957073;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.count = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1873957073);
            outputSerializedData.writeInt32(this.flags);
            this.reaction.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.count);
        }
    }

    public static class TL_replyInlineMarkup extends ReplyMarkup {
        public static final int constructor = -1297000592;
        public ArrayList<TL_keyboard.KeyboardInlineButtonRow> rows = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.force_reply = TLObject.hasFlag(readInt32, 32);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 12), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1297000592);
            int flag = TLObject.setFlag(this.flags, 32, this.force_reply);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    public static class TL_replyInlineMarkup_layer228 extends TL_replyInlineMarkup {
        public static final int constructor = 1218642516;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 12), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1218642516);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    public static class TL_replyInlineMarkup_layer228_old extends TL_replyInlineMarkup {
        public static final int constructor = 1492647094;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.force_reply = TLObject.hasFlag(readInt32, 32);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 12), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1492647094);
            int flag = TLObject.setFlag(this.flags, 32, this.force_reply);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    public static class TL_replyKeyboardForceReply extends ReplyMarkup {
        public static final int constructor = -2035021048;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.single_use = TLObject.hasFlag(readInt32, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.placeholder = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2035021048);
            int flag = TLObject.setFlag(this.flags, 2, this.single_use);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.selective);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.placeholder);
            }
        }
    }

    public static class TL_replyKeyboardForceReply_layer129 extends TL_replyKeyboardForceReply {
        public static final int constructor = -200242528;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.single_use = TLObject.hasFlag(readInt32, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-200242528);
            int flag = TLObject.setFlag(this.flags, 2, this.single_use);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.selective);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    public static class TL_replyKeyboardHide extends ReplyMarkup {
        public static final int constructor = -1606526075;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.selective = TLObject.hasFlag(readInt32, 4);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1606526075);
            int flag = TLObject.setFlag(this.flags, 4, this.selective);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
        }
    }

    public static class TL_replyKeyboardMarkup extends ReplyMarkup {
        public static final int constructor = -2049074735;
        public ArrayList<g9c> rows = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.resize = TLObject.hasFlag(readInt32, 1);
            this.single_use = TLObject.hasFlag(this.flags, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
            this.is_persistent = TLObject.hasFlag(this.flags, 16);
            this.force_reply = TLObject.hasFlag(this.flags, 32);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 13), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.placeholder = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2049074735);
            int flag = TLObject.setFlag(this.flags, 1, this.resize);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.single_use);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.selective);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.is_persistent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.force_reply);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            Vector.serialize(outputSerializedData, this.rows);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.placeholder);
            }
        }
    }

    public static class TL_replyKeyboardMarkup_layer129 extends TL_replyKeyboardMarkup {
        public static final int constructor = 889353612;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.resize = TLObject.hasFlag(readInt32, 1);
            this.single_use = TLObject.hasFlag(this.flags, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 13), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(889353612);
            int flag = TLObject.setFlag(this.flags, 1, this.resize);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.single_use);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.selective);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    public static class TL_requestPeerTypeBroadcast extends RequestPeerType {
        public static final int constructor = 865857388;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = Boolean.valueOf(TLObject.hasFlag(readInt32, 1));
            if (TLObject.hasFlag(this.flags, 8)) {
                this.has_username = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.user_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.bot_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            outputSerializedData.writeInt32(865857388);
            int i = this.flags;
            Boolean bool = this.creator;
            boolean z4 = false;
            if (bool != null && bool.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.user_admin_rights != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            if (this.bot_admin_rights != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z3);
            this.flags = flag3;
            if (this.has_username != null) {
                z4 = true;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z4);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            Boolean bool2 = this.has_username;
            if (bool2 != null) {
                outputSerializedData.writeBool(bool2.booleanValue());
            }
            jqb jqbVar = this.user_admin_rights;
            if (jqbVar != null) {
                jqbVar.serializeToStream(outputSerializedData);
            }
            jqb jqbVar2 = this.bot_admin_rights;
            if (jqbVar2 != null) {
                jqbVar2.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_requestPeerTypeChat extends RequestPeerType {
        public static final int constructor = -906990053;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bot_participant = Boolean.valueOf(TLObject.hasFlag(readInt32, 32));
            this.creator = Boolean.valueOf(TLObject.hasFlag(this.flags, 1));
            if (TLObject.hasFlag(this.flags, 8)) {
                this.has_username = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.forum = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.user_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.bot_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            outputSerializedData.writeInt32(-906990053);
            int i = this.flags;
            Boolean bool = this.creator;
            boolean z6 = false;
            if (bool != null && bool.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.user_admin_rights != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            if (this.bot_admin_rights != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z3);
            this.flags = flag3;
            if (this.has_username != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z4);
            this.flags = flag4;
            if (this.forum != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int flag5 = TLObject.setFlag(flag4, 16, z5);
            this.flags = flag5;
            Boolean bool2 = this.bot_participant;
            if (bool2 != null && bool2.booleanValue()) {
                z6 = true;
            }
            int flag6 = TLObject.setFlag(flag5, 32, z6);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            Boolean bool3 = this.has_username;
            if (bool3 != null) {
                outputSerializedData.writeBool(bool3.booleanValue());
            }
            Boolean bool4 = this.forum;
            if (bool4 != null) {
                outputSerializedData.writeBool(bool4.booleanValue());
            }
            jqb jqbVar = this.user_admin_rights;
            if (jqbVar != null) {
                jqbVar.serializeToStream(outputSerializedData);
            }
            jqb jqbVar2 = this.bot_admin_rights;
            if (jqbVar2 != null) {
                jqbVar2.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_requestPeerTypeCreateBot extends RequestPeerType {
        public static final int constructor = 1048699000;
        public boolean bot_managed;
        public String suggested_name;
        public String suggested_username;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bot_managed = TLObject.hasFlag(readInt32, 1);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.suggested_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.suggested_username = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1048699000);
            boolean z2 = true;
            int flag = TLObject.setFlag(this.flags, 1, this.bot_managed);
            this.flags = flag;
            if (this.suggested_name != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z);
            this.flags = flag2;
            if (this.suggested_username == null) {
                z2 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z2);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.suggested_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.suggested_username);
            }
        }
    }

    public static class TL_requestPeerTypeUser extends RequestPeerType {
        public static final int constructor = 1597737472;
        public Boolean bot;
        public Boolean premium;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.bot = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.premium = Boolean.valueOf(inputSerializedData.readBool(z));
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1597737472);
            int i = this.flags;
            boolean z2 = false;
            if (this.bot != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.premium != null) {
                z2 = true;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            Boolean bool = this.bot;
            if (bool != null) {
                outputSerializedData.writeBool(bool.booleanValue());
            }
            Boolean bool2 = this.premium;
            if (bool2 != null) {
                outputSerializedData.writeBool(bool2.booleanValue());
            }
        }
    }

    public static class TL_simpleWebViewResultUrl extends TLObject {
        public static final int constructor = -2010155333;
        public String url;

        public static TL_simpleWebViewResultUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_simpleWebViewResultUrl tL_simpleWebViewResultUrl;
            if (-2010155333 != i) {
                tL_simpleWebViewResultUrl = null;
            } else {
                tL_simpleWebViewResultUrl = new TL_simpleWebViewResultUrl();
            }
            return (TL_simpleWebViewResultUrl) TLObject.TLdeserialize(TL_simpleWebViewResultUrl.class, tL_simpleWebViewResultUrl, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2010155333);
            outputSerializedData.writeString(this.url);
        }
    }

    public static class TL_stickerSet_layer121 extends yzc {
        public static final int constructor = -290164953;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            PhotoSize TLdeserialize;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.archived = TLObject.hasFlag(readInt32, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.installed_date = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16) && (TLdeserialize = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z)) != null) {
                this.thumbs.add(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumb_dc_id = inputSerializedData.readInt32(z);
            }
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-290164953);
            int flag = TLObject.setFlag(this.flags, 2, this.archived);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.official);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.masks);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.installed_date);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumbs.get(0).serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.thumb_dc_id);
            }
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    public static class TL_stickerSet_layer126 extends yzc {
        public static final int constructor = 1088567208;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.archived = TLObject.hasFlag(readInt32, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.installed_date = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumbs = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumb_dc_id = inputSerializedData.readInt32(z);
            }
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1088567208);
            int flag = TLObject.setFlag(this.flags, 2, this.archived);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.official);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.masks);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.installed_date);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.thumb_dc_id);
            }
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    public static class TL_stickerSet_layer75 extends yzc {
        public static final int constructor = -852477119;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.installed = TLObject.hasFlag(readInt32, 1);
            this.archived = TLObject.hasFlag(this.flags, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-852477119);
            int flag = TLObject.setFlag(this.flags, 1, this.installed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.archived);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.official);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.masks);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    public static class TL_stickerSet_layer97 extends yzc {
        public static final int constructor = 1787870391;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            PhotoSize TLdeserialize;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.archived = TLObject.hasFlag(readInt32, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.installed_date = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16) && (TLdeserialize = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z)) != null) {
                this.thumbs.add(TLdeserialize);
            }
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1787870391);
            int flag = TLObject.setFlag(this.flags, 2, this.archived);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.official);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.masks);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.installed_date);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumbs.get(0).serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    public static class TL_textWithEntities extends TLObject implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
        public static final int constructor = 1964978502;
        public static final String constructorName = "textWithEntities";
        public String text = "";
        public ArrayList<fec> entities = new ArrayList<>();

        public static TL_textWithEntities TLJsonDeserialize(TLJsonParser tLJsonParser) {
            if (TextUtils.equals(tLJsonParser.readString("_"), "textWithEntities")) {
                try {
                    TL_textWithEntities tL_textWithEntities = new TL_textWithEntities();
                    tL_textWithEntities.deserializeFromJson(tLJsonParser);
                    return tL_textWithEntities;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return null;
                }
            }
            return null;
        }

        public static TL_textWithEntities TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_textWithEntities tL_textWithEntities;
            if (1964978502 != i) {
                tL_textWithEntities = null;
            } else {
                tL_textWithEntities = new TL_textWithEntities();
            }
            return (TL_textWithEntities) TLObject.TLdeserialize(TL_textWithEntities.class, tL_textWithEntities, inputSerializedData, i, z);
        }

        @Override
        public void deserializeFromJson(TLJsonParser tLJsonParser) {
            this.text = tLJsonParser.readString("text");
            ArrayList<fec> readVector = tLJsonParser.readVector("entities", new vb((byte) 12));
            this.entities = readVector;
            d0f.i(this.text, readVector);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TL_textWithEntities) {
                TL_textWithEntities tL_textWithEntities = (TL_textWithEntities) obj;
                if (TextUtils.equals(this.text, tL_textWithEntities.text) && cw6.N(this.entities, tL_textWithEntities.entities)) {
                    return true;
                }
                return false;
            } else if ((obj instanceof String) && this.entities.isEmpty() && TextUtils.equals(this.text, (String) obj)) {
                return true;
            } else {
                return false;
            }
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.text = inputSerializedData.readString(z);
            ArrayList<fec> deserialize = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            this.entities = deserialize;
            d0f.i(this.text, deserialize);
        }

        @Override
        public void serializeToJson(TLJsonBuilder tLJsonBuilder) {
            tLJsonBuilder.writeString("_", "textWithEntities");
            tLJsonBuilder.writeString("text", this.text);
            tLJsonBuilder.writeVector("entities", this.entities);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1964978502);
            outputSerializedData.writeString(this.text);
            Vector.serialize(outputSerializedData, this.entities);
        }
    }

    public static class TL_themeSettings_layer131 extends e1d {
        public static final int constructor = -1676371894;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32;
            int readInt322;
            this.flags = inputSerializedData.readInt32(z);
            this.base_theme = dlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.accent_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1) && (readInt322 = inputSerializedData.readInt32(z)) != 0) {
                this.message_colors.add(Integer.valueOf(readInt322));
            }
            if (TLObject.hasFlag(this.flags, 1) && (readInt32 = inputSerializedData.readInt32(z)) != 0) {
                this.message_colors.add(0, Integer.valueOf(readInt32));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.wallpaper = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            int i;
            outputSerializedData.writeInt32(-1676371894);
            outputSerializedData.writeInt32(this.flags);
            this.base_theme.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.accent_color);
            int i2 = 0;
            if (TLObject.hasFlag(this.flags, 1)) {
                if (this.message_colors.size() > 1) {
                    i = this.message_colors.get(1).intValue();
                } else {
                    i = 0;
                }
                outputSerializedData.writeInt32(i);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                if (this.message_colors.size() > 0) {
                    i2 = this.message_colors.get(0).intValue();
                }
                outputSerializedData.writeInt32(i2);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.wallpaper.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_userContact_old extends TL_userContact_old2 {
        public static final int constructor = -218397927;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-218397927);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userContact_old2 extends s8d {
        public static final int constructor = -894214632;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-894214632);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userDeleted_old extends TL_userDeleted_old2 {
        public static final int constructor = -1298475060;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1298475060);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
        }
    }

    public static class TL_userDeleted_old2 extends s8d {
        public static final int constructor = -704549510;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-704549510);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
        }
    }

    public static class TL_userForeign_old extends TL_userForeign_old2 {
        public static final int constructor = 1377093789;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1377093789);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt64(this.access_hash);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userForeign_old2 extends s8d {
        public static final int constructor = 123533224;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(123533224);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeInt64(this.access_hash);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userFull_layer101 extends u8d {
        public static final int constructor = 1951750604;
        public TL_contacts_link_layer101 link;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.link = TL_contacts_link_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1951750604);
            int flag = TLObject.setFlag(this.flags, 1, this.blocked);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.link.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
            }
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            outputSerializedData.writeInt32(this.common_chats_count);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
        }
    }

    public static class TL_userFull_layer123 extends u8d {
        public static final int constructor = -302941166;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, 4096);
            this.video_calls_available = TLObject.hasFlag(this.flags, 8192);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-302941166);
            int flag = TLObject.setFlag(this.flags, 1, this.blocked);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.has_scheduled);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
            }
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            outputSerializedData.writeInt32(this.common_chats_count);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
        }
    }

    public static class TL_userFull_layer131 extends u8d {
        public static final int constructor = 328899191;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, 4096);
            this.video_calls_available = TLObject.hasFlag(this.flags, 8192);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.ttl_period = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(328899191);
            int flag = TLObject.setFlag(this.flags, 1, this.blocked);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.has_scheduled);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 8192, this.video_calls_available);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
            }
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            outputSerializedData.writeInt32(this.common_chats_count);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt32(this.ttl_period);
            }
        }
    }

    public static class TL_userFull_layer134 extends u8d {
        public static final int constructor = -694681851;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, 4096);
            this.video_calls_available = TLObject.hasFlag(this.flags, 8192);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.ttl_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.theme = jbi.a(inputSerializedData.readString(z));
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            String str;
            outputSerializedData.writeInt32(-694681851);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.blocked);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4096, this.has_scheduled);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 8192, this.video_calls_available);
            this.flags = flag6;
            dtb dtbVar = this.theme;
            if (dtbVar instanceof etb) {
                str = ((etb) dtbVar).emoticon;
            } else {
                str = null;
            }
            if (str == null) {
                z = false;
            }
            int flag7 = TLObject.setFlag(flag6, 32768, z);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
            }
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            outputSerializedData.writeInt32(this.common_chats_count);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt32(this.ttl_period);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeString(str);
            }
        }
    }

    public static class TL_userFull_layer98 extends u8d {
        public static final int constructor = -1901811583;
        public TL_contacts_link_layer101 link;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.link = TL_contacts_link_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1901811583);
            int flag = TLObject.setFlag(this.flags, 1, this.blocked);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.link.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
            }
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            outputSerializedData.writeInt32(this.common_chats_count);
        }
    }

    public static class TL_userProfilePhoto_layer115 extends r9d {
        public static final int constructor = -321430132;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-321430132);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_userProfilePhoto_layer126 extends r9d {
        public static final int constructor = 1775479590;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1775479590);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_userProfilePhoto_layer127 extends r9d {
        public static final int constructor = -865771401;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stripped_thumb = inputSerializedData.readByteArray(z);
                try {
                    this.strippedBitmap = new BitmapDrawable(sq5.B("b", this.stripped_thumb));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-865771401);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeByteArray(this.stripped_thumb);
            }
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    public static class TL_userProfilePhoto_layer97 extends r9d {
        public static final int constructor = -715532088;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-715532088);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userProfilePhoto_old extends r9d {
        public static final int constructor = -1727196013;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1727196013);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userRequest_old extends TL_userRequest_old2 {
        public static final int constructor = 585682608;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(585682608);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userRequest_old2 extends s8d {
        public static final int constructor = -640891665;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-640891665);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_userSelf_old extends TL_userSelf_old3 {
        public static final int constructor = 1912944108;
        private boolean inactive;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.inactive = inputSerializedData.readBool(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1912944108);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.inactive);
        }
    }

    public static class TL_userSelf_old2 extends TL_userSelf_old3 {
        public static final int constructor = 1879553105;
        private boolean inactive;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.inactive = inputSerializedData.readBool(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1879553105);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.inactive);
        }
    }

    public static class TL_userSelf_old3 extends s8d {
        public static final int constructor = 476112392;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(476112392);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_user_layer166 extends ead {
        public static final int constructor = -346018011;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.self = TLObject.hasFlag(readInt32, 1024);
            this.contact = TLObject.hasFlag(this.flags, 2048);
            this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
            this.deleted = TLObject.hasFlag(this.flags, 8192);
            this.bot = TLObject.hasFlag(this.flags, 16384);
            this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
            this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
            this.verified = TLObject.hasFlag(this.flags, 131072);
            this.restricted = TLObject.hasFlag(this.flags, 262144);
            this.min = TLObject.hasFlag(this.flags, 1048576);
            this.bot_inline_geo = TLObject.hasFlag(this.flags, 2097152);
            this.support = TLObject.hasFlag(this.flags, 8388608);
            this.scam = TLObject.hasFlag(this.flags, 16777216);
            this.apply_min_photo = TLObject.hasFlag(this.flags, 33554432);
            this.fake = TLObject.hasFlag(this.flags, 67108864);
            this.bot_attach_menu = TLObject.hasFlag(this.flags, 134217728);
            this.premium = TLObject.hasFlag(this.flags, 268435456);
            this.attach_menu_enabled = TLObject.hasFlag(this.flags, 536870912);
            int readInt322 = inputSerializedData.readInt32(z);
            this.flags2 = readInt322;
            this.bot_can_edit = TLObject.hasFlag(readInt322, 2);
            this.close_friend = TLObject.hasFlag(this.flags2, 4);
            this.stories_hidden = TLObject.hasFlag(this.flags2, 8);
            this.stories_unavailable = TLObject.hasFlag(this.flags2, 16);
            this.id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.last_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.username = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.phone = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.bot_info_version = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une((byte) 4), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.bot_inline_placeholder = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                this.lang_code = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.emoji_status = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new une((byte) 5), z);
            }
            try {
                if (TLObject.hasFlag(this.flags2, 32)) {
                    ?? tLObject = new TLObject();
                    this.stories_max_id = tLObject;
                    tLObject.flags |= 2;
                    tLObject.max_id = inputSerializedData.readInt32(z);
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                dnc dncVar = new dnc();
                this.color = dncVar;
                dncVar.flags |= 1;
                dncVar.color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                dnc dncVar2 = this.color;
                if (dncVar2 == null) {
                    dncVar2 = new dnc();
                    this.color = dncVar2;
                }
                dncVar2.background_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            int i;
            if (this.username == null) {
                this.flags &= -9;
            }
            outputSerializedData.writeInt32(-346018011);
            int flag = TLObject.setFlag(this.flags, 1024, this.self);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2048, this.contact);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4096, this.mutual_contact);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8192, this.deleted);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.bot);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.bot_chat_history);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 65536, this.bot_nochats);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 131072, this.verified);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 262144, this.restricted);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.min);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 2097152, this.bot_inline_geo);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 8388608, this.support);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 16777216, this.scam);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 33554432, this.apply_min_photo);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, 67108864, this.fake);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, 134217728, this.bot_attach_menu);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, 268435456, this.premium);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, 536870912, this.attach_menu_enabled);
            this.flags = flag18;
            outputSerializedData.writeInt32(flag18);
            int flag19 = TLObject.setFlag(this.flags2, 2, this.bot_can_edit);
            this.flags2 = flag19;
            int flag20 = TLObject.setFlag(flag19, 4, this.close_friend);
            this.flags2 = flag20;
            int flag21 = TLObject.setFlag(flag20, 8, this.stories_hidden);
            this.flags2 = flag21;
            int flag22 = TLObject.setFlag(flag21, 16, this.stories_unavailable);
            this.flags2 = flag22;
            outputSerializedData.writeInt32(flag22);
            outputSerializedData.writeInt64(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.first_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.last_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.username);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.phone);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.status.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt32(this.bot_info_version);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                Vector.serialize(outputSerializedData, this.restriction_reason);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                outputSerializedData.writeString(this.bot_inline_placeholder);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                outputSerializedData.writeString(this.lang_code);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.emoji_status.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                Vector.serialize(outputSerializedData, this.usernames);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                grc grcVar = this.stories_max_id;
                if (grcVar == null) {
                    i = 0;
                } else {
                    i = grcVar.max_id;
                }
                outputSerializedData.writeInt32(i);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                outputSerializedData.writeInt32(this.color.color);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                outputSerializedData.writeInt64(this.color.background_emoji_id);
            }
        }
    }

    public static class TL_user_layer185 extends ead {
        public static final int constructor = 1340722400;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.self = TLObject.hasFlag(readInt32, 1024);
            this.contact = TLObject.hasFlag(this.flags, 2048);
            this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
            this.deleted = TLObject.hasFlag(this.flags, 8192);
            this.bot = TLObject.hasFlag(this.flags, 16384);
            this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
            this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
            this.verified = TLObject.hasFlag(this.flags, 131072);
            this.restricted = TLObject.hasFlag(this.flags, 262144);
            this.min = TLObject.hasFlag(this.flags, 1048576);
            this.bot_inline_geo = TLObject.hasFlag(this.flags, 2097152);
            this.support = TLObject.hasFlag(this.flags, 8388608);
            this.scam = TLObject.hasFlag(this.flags, 16777216);
            this.apply_min_photo = TLObject.hasFlag(this.flags, 33554432);
            this.fake = TLObject.hasFlag(this.flags, 67108864);
            this.bot_attach_menu = TLObject.hasFlag(this.flags, 134217728);
            this.premium = TLObject.hasFlag(this.flags, 268435456);
            this.attach_menu_enabled = TLObject.hasFlag(this.flags, 536870912);
            int readInt322 = inputSerializedData.readInt32(z);
            this.flags2 = readInt322;
            this.bot_can_edit = TLObject.hasFlag(readInt322, 2);
            this.close_friend = TLObject.hasFlag(this.flags2, 4);
            this.stories_hidden = TLObject.hasFlag(this.flags2, 8);
            this.stories_unavailable = TLObject.hasFlag(this.flags2, 16);
            this.contact_require_premium = TLObject.hasFlag(this.flags2, 1024);
            this.bot_business = TLObject.hasFlag(this.flags2, 2048);
            this.id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.last_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.username = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.phone = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.bot_info_version = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une((byte) 4), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.bot_inline_placeholder = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                this.lang_code = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.emoji_status = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new une((byte) 5), z);
            }
            try {
                if (TLObject.hasFlag(this.flags2, 32)) {
                    ?? tLObject = new TLObject();
                    this.stories_max_id = tLObject;
                    tLObject.flags |= 2;
                    tLObject.max_id = inputSerializedData.readInt32(z);
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                this.color = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                this.profile_color = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 4096)) {
                this.bot_active_users = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            int i;
            if (this.username == null) {
                this.flags &= -9;
            }
            outputSerializedData.writeInt32(1340722400);
            int flag = TLObject.setFlag(this.flags, 1024, this.self);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2048, this.contact);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4096, this.mutual_contact);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8192, this.deleted);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.bot);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.bot_chat_history);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 65536, this.bot_nochats);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 131072, this.verified);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 262144, this.restricted);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.min);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 2097152, this.bot_inline_geo);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 8388608, this.support);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 16777216, this.scam);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 33554432, this.apply_min_photo);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, 67108864, this.fake);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, 134217728, this.bot_attach_menu);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, 268435456, this.premium);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, 536870912, this.attach_menu_enabled);
            this.flags = flag18;
            outputSerializedData.writeInt32(flag18);
            int flag19 = TLObject.setFlag(this.flags2, 2, this.bot_can_edit);
            this.flags2 = flag19;
            int flag20 = TLObject.setFlag(flag19, 4, this.close_friend);
            this.flags2 = flag20;
            int flag21 = TLObject.setFlag(flag20, 8, this.stories_hidden);
            this.flags2 = flag21;
            int flag22 = TLObject.setFlag(flag21, 16, this.stories_unavailable);
            this.flags2 = flag22;
            int flag23 = TLObject.setFlag(flag22, 1024, this.contact_require_premium);
            this.flags2 = flag23;
            int flag24 = TLObject.setFlag(flag23, 2048, this.bot_business);
            this.flags2 = flag24;
            outputSerializedData.writeInt32(flag24);
            outputSerializedData.writeInt64(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.first_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.last_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.username);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.phone);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.status.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeInt32(this.bot_info_version);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                Vector.serialize(outputSerializedData, this.restriction_reason);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                outputSerializedData.writeString(this.bot_inline_placeholder);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                outputSerializedData.writeString(this.lang_code);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.emoji_status.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                Vector.serialize(outputSerializedData, this.usernames);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                grc grcVar = this.stories_max_id;
                if (grcVar == null) {
                    i = 0;
                } else {
                    i = grcVar.max_id;
                }
                outputSerializedData.writeInt32(i);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                dnc dncVar = this.color;
                if (dncVar == null) {
                    dncVar = new dnc();
                    this.color = dncVar;
                }
                dncVar.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                dnc dncVar2 = this.profile_color;
                if (dncVar2 == null) {
                    dncVar2 = new dnc();
                    this.profile_color = dncVar2;
                }
                dncVar2.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 4096)) {
                outputSerializedData.writeInt32(this.bot_active_users);
            }
        }
    }

    public static class TL_videoEmpty_layer45 extends Video {
        public static final int constructor = -1056548696;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1056548696);
            outputSerializedData.writeInt64(this.id);
        }
    }

    public static class TL_videoEncrypted extends TL_video_layer45 {
        public static final int constructor = 1431655763;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1431655763);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    public static class TL_videoSize_layer115 extends ebd {
        public static final int constructor = 1130084743;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1130084743);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    public static class TL_videoSize_layer127 extends ebd {
        public static final int constructor = -399391402;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.video_start_ts = inputSerializedData.readDouble(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-399391402);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeDouble(this.video_start_ts);
            }
        }
    }

    public static class TL_video_layer45 extends Video {
        public static final int constructor = -148338733;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-148338733);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_video_old extends TL_video_layer45 {
        public static final int constructor = 1510253727;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1510253727);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_video_old2 extends TL_video_layer45 {
        public static final int constructor = 948937617;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(948937617);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_video_old3 extends TL_video_layer45 {
        public static final int constructor = -291550643;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-291550643);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_wallPaper_layer94 extends mbd {
        public static final int constructor = -263220756;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.isDefault = TLObject.hasFlag(this.flags, 2);
            this.access_hash = inputSerializedData.readInt64(z);
            this.slug = inputSerializedData.readString(z);
            this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-263220756);
            outputSerializedData.writeInt64(this.id);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.isDefault);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.slug);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_webPageAttributeStarGiftAuction_layer219 extends wcd {
        public static final int constructor = 55150251;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.end_date = inputSerializedData.readInt32(z);
            this.center_color = inputSerializedData.readInt32(z);
            this.edge_color = inputSerializedData.readInt32(z);
            this.text_color = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(55150251);
            this.gift.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.end_date);
            outputSerializedData.writeInt32(this.center_color);
            outputSerializedData.writeInt32(this.edge_color);
            outputSerializedData.writeInt32(this.text_color);
        }
    }

    public static class TL_webPageUrlPending extends tcd {
        public static final int constructor = -736472729;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-736472729);
            outputSerializedData.writeString(this.url);
        }
    }

    public static class TL_webPage_layer107 extends edd {
        public static final int constructor = -94051982;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.url = inputSerializedData.readString(z);
            this.display_url = inputSerializedData.readString(z);
            this.hash = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.type = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.site_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.embed_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.embed_type = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.embed_width = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.embed_height = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.duration = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                ArrayList deserialize = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
                bdd bddVar = new bdd();
                bddVar.documents.addAll(deserialize);
                this.attributes.add(bddVar);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.cached_page = vjc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-94051982);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeString(this.display_url);
            outputSerializedData.writeInt32(this.hash);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.type);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.site_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.embed_url);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.embed_type);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.embed_width);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.embed_height);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.duration);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeString(this.author);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                Vector.serialize(outputSerializedData, new ArrayList());
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.cached_page.serializeToStream(outputSerializedData);
            }
        }
    }

    public static abstract class Video extends TLObject {
        public long access_hash;
        public String caption;
        public int date;
        public int dc_id;
        public int duration;
        public int h;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String mime_type;
        public int size;
        public PhotoSize thumb;
        public long user_id;
        public int w;

        public static Video TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_videoEmpty_layer45;
            switch (i) {
                case -1056548696:
                    tL_videoEmpty_layer45 = new TL_videoEmpty_layer45();
                    break;
                case -291550643:
                    tL_videoEmpty_layer45 = new TL_video_old3();
                    break;
                case -148338733:
                    tL_videoEmpty_layer45 = new TL_video_layer45();
                    break;
                case 948937617:
                    tL_videoEmpty_layer45 = new TL_video_old2();
                    break;
                case 1431655763:
                    tL_videoEmpty_layer45 = new TL_videoEncrypted();
                    break;
                case 1510253727:
                    tL_videoEmpty_layer45 = new TL_video_old();
                    break;
                default:
                    tL_videoEmpty_layer45 = null;
                    break;
            }
            return (Video) TLObject.TLdeserialize(Video.class, tL_videoEmpty_layer45, inputSerializedData, i, z);
        }
    }

    public static <T extends TLObject> T deserialize(T t, InputSerializedData inputSerializedData, boolean z) {
        t.readParams(inputSerializedData, z);
        return t;
    }

    public static jqb mergeAdminRights(TL_channelAdminRights_layer92 tL_channelAdminRights_layer92) {
        if (tL_channelAdminRights_layer92 == null) {
            return null;
        }
        ?? tLObject = new TLObject();
        tLObject.change_info = tL_channelAdminRights_layer92.change_info;
        tLObject.post_messages = tL_channelAdminRights_layer92.post_messages;
        tLObject.edit_messages = tL_channelAdminRights_layer92.edit_messages;
        tLObject.delete_messages = tL_channelAdminRights_layer92.delete_messages;
        tLObject.ban_users = tL_channelAdminRights_layer92.ban_users;
        tLObject.invite_users = tL_channelAdminRights_layer92.invite_users;
        tLObject.pin_messages = tL_channelAdminRights_layer92.pin_messages;
        tLObject.add_admins = tL_channelAdminRights_layer92.add_admins;
        return tLObject;
    }

    public static TL_chatBannedRights mergeBannedRights(TL_channelBannedRights_layer92 tL_channelBannedRights_layer92) {
        if (tL_channelBannedRights_layer92 == null) {
            return null;
        }
        TL_chatBannedRights tL_chatBannedRights = new TL_chatBannedRights();
        tL_chatBannedRights.view_messages = tL_channelBannedRights_layer92.view_messages;
        tL_chatBannedRights.send_messages = tL_channelBannedRights_layer92.send_messages;
        boolean z = tL_channelBannedRights_layer92.send_media;
        tL_chatBannedRights.send_media = z;
        tL_chatBannedRights.send_stickers = tL_channelBannedRights_layer92.send_stickers;
        tL_chatBannedRights.send_gifs = tL_channelBannedRights_layer92.send_gifs;
        tL_chatBannedRights.send_games = tL_channelBannedRights_layer92.send_games;
        tL_chatBannedRights.send_inline = tL_channelBannedRights_layer92.send_inline;
        tL_chatBannedRights.embed_links = tL_channelBannedRights_layer92.embed_links;
        tL_chatBannedRights.send_polls = z;
        tL_chatBannedRights.change_info = true;
        tL_chatBannedRights.invite_users = true;
        tL_chatBannedRights.pin_messages = true;
        tL_chatBannedRights.until_date = tL_channelBannedRights_layer92.until_date;
        return tL_chatBannedRights;
    }

    public static class TL_messages_sendEncryptedMultiMedia extends TLMethod<xod> {
        public static final int constructor = -892679478;
        public ArrayList<TL_decryptedMessage> messages = new ArrayList<>();
        public ArrayList<f1c> files = new ArrayList<>();

        @Override
        public String getName() {
            return "messages.sendEncryptedMultiMedia";
        }

        @Override
        public xod deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return xod.a(inputSerializedData, i, z);
        }

        @Override
        public void freeResources() {
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
        }
    }

    public static class TL_messages_sendMedia extends TLMethod<g8d> {
        public static final int constructor = 1471117002;
        public long allow_paid_stars;
        public boolean background;
        public boolean clear_draft;
        public long effect;
        public ArrayList<fec> entities = new ArrayList<>();
        public long ephemeralReceiverBotId;
        public int flags;
        public boolean invert_media;
        public v2c media;
        public String message;
        public boolean noforwards;
        public h4c peer;
        public i5c quick_reply_shortcut;
        public long random_id;
        public ReplyMarkup reply_markup;
        public l5c reply_to;
        public int schedule_date;
        public int schedule_repeat_period;
        public h4c send_as;
        public boolean silent;
        public b1d suggested_post;
        public boolean transcribed;
        public ArrayList<z1d> transcription_timestamps;
        public boolean update_stickersets_order;

        @Override
        public String getName() {
            return "messages.sendMedia";
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            if (this.ephemeralReceiverBotId != 0) {
                this.peer = new TLObject();
            }
            outputSerializedData.writeInt32(1471117002);
            int flag = TLObject.setFlag(this.flags, 32, this.silent);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.background);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.clear_draft);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16384, this.noforwards);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32768, this.update_stickersets_order);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 65536, this.invert_media);
            this.flags = flag6;
            boolean z2 = false;
            if (this.suggested_post != null) {
                z = true;
            } else {
                z = false;
            }
            int flag7 = TLObject.setFlag(flag6, 4194304, z);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 33554432, this.transcribed);
            this.flags = flag8;
            if (this.transcription_timestamps != null) {
                z2 = true;
            }
            int flag9 = TLObject.setFlag(flag8, 67108864, z2);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
            this.media.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 67108864)) {
                Vector.serialize(outputSerializedData, this.transcription_timestamps);
            }
            outputSerializedData.writeInt64(this.random_id);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                outputSerializedData.writeInt32(this.schedule_repeat_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.send_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.quick_reply_shortcut.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.effect);
            }
            if (TLObject.hasFlag(this.flags, 2097152)) {
                outputSerializedData.writeInt64(this.allow_paid_stars);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                this.suggested_post.serializeToStream(outputSerializedData);
            }
        }

        @Override
        public g8d deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return g8d.a(inputSerializedData, i, z);
        }
    }

    public static class TL_messages_sendMessage extends TLMethod<g8d> {
        public static final int constructor = -17526942;
        public boolean allow_paid_floodskip;
        public long allow_paid_stars;
        public boolean background;
        public boolean clear_draft;
        public long effect;
        public ArrayList<fec> entities = new ArrayList<>();
        public long ephemeralReceiverBotId;
        public int flags;
        public boolean invert_media;
        public String message;
        public boolean no_webpage;
        public boolean noforwards;
        public h4c peer;
        public i5c quick_reply_shortcut;
        public long random_id;
        public ReplyMarkup reply_markup;
        public l5c reply_to;
        public w5c rich_message;
        public int schedule_date;
        public int schedule_repeat_period;
        public h4c send_as;
        public boolean silent;
        public b1d suggested_post;
        public boolean update_stickersets_order;

        @Override
        public String getName() {
            return "messages.sendMessage";
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            if (this.ephemeralReceiverBotId != 0) {
                this.peer = new TLObject();
            }
            outputSerializedData.writeInt32(-17526942);
            int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 32, this.silent);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.background);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.clear_draft);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.update_stickersets_order);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 65536, this.invert_media);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 524288, this.allow_paid_floodskip);
            this.flags = flag8;
            boolean z2 = false;
            if (this.suggested_post != null) {
                z = true;
            } else {
                z = false;
            }
            int flag9 = TLObject.setFlag(flag8, 4194304, z);
            this.flags = flag9;
            if (this.rich_message != null) {
                z2 = true;
            }
            int flag10 = TLObject.setFlag(flag9, 8388608, z2);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.message);
            outputSerializedData.writeInt64(this.random_id);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                outputSerializedData.writeInt32(this.schedule_repeat_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.send_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.quick_reply_shortcut.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.effect);
            }
            if (TLObject.hasFlag(this.flags, 2097152)) {
                outputSerializedData.writeInt64(this.allow_paid_stars);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                this.suggested_post.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8388608)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
        }

        @Override
        public g8d deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return g8d.a(inputSerializedData, i, z);
        }
    }

    public static class TL_documentAttributeSticker_old extends pvb {
        public static final int constructor = -83208409;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-83208409);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_sendMessageUploadAudioAction_old extends kvc {
        public static final int constructor = -424899985;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-424899985);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_sendMessageUploadDocumentAction_old extends lvc {
        public static final int constructor = -1884362354;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1884362354);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_sendMessageUploadPhotoAction_old extends mvc {
        public static final int constructor = -1727382502;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1727382502);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_sendMessageUploadRoundAction_layer66 extends nvc {
        public static final int constructor = -1150187996;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1150187996);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_sendMessageUploadVideoAction_old extends ovc {
        public static final int constructor = -1845219337;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1845219337);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_userStatusHidden extends t9d {
        public static final int constructor = -813865807;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-813865807);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static abstract class PhotoSize extends TLObject {
        public byte[] bytes;
        public int gradientBottomColor;
        public int gradientTopColor;
        public int h;
        public FileLocation location;
        public int size;
        public String type;
        public int w;

        public static PhotoSize TLdeserialize(long j, long j2, long j3, InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_photoPathSize;
            int i2;
            switch (i) {
                case -668906175:
                    tL_photoPathSize = new TL_photoPathSize();
                    break;
                case -525288402:
                    tL_photoPathSize = new TL_photoStrippedSize();
                    break;
                case -374917894:
                    tL_photoPathSize = new TL_photoCachedSize_layer127();
                    break;
                case -96535659:
                    tL_photoPathSize = new TL_photoSizeProgressive();
                    break;
                case 35527382:
                    tL_photoPathSize = new TL_photoCachedSize();
                    break;
                case 236446268:
                    tL_photoPathSize = new TL_photoSizeEmpty();
                    break;
                case 1520986705:
                    tL_photoPathSize = new TL_photoSizeProgressive_layer127();
                    break;
                case 1976012384:
                    tL_photoPathSize = new TL_photoSize();
                    break;
                case 2009052699:
                    tL_photoPathSize = new TL_photoSize_layer127();
                    break;
                default:
                    tL_photoPathSize = null;
                    break;
            }
            PhotoSize photoSize = (PhotoSize) TLObject.TLdeserialize(PhotoSize.class, tL_photoPathSize, inputSerializedData, i, z);
            if (photoSize != null && photoSize.location == null) {
                if (!TextUtils.isEmpty(photoSize.type) && (j != 0 || j2 != 0 || j3 != 0)) {
                    TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TL_fileLocationToBeDeprecated();
                    photoSize.location = tL_fileLocationToBeDeprecated;
                    if (i2 != 0) {
                        tL_fileLocationToBeDeprecated.volume_id = -j;
                        tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0);
                        return photoSize;
                    } else if (j2 != 0) {
                        tL_fileLocationToBeDeprecated.volume_id = -j2;
                        tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0) + 1000;
                        return photoSize;
                    } else if (j3 != 0) {
                        tL_fileLocationToBeDeprecated.volume_id = -j3;
                        tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0) + 2000;
                        return photoSize;
                    }
                } else {
                    photoSize.location = new TL_fileLocationUnavailable();
                }
            }
            return photoSize;
        }

        public static PhotoSize TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLdeserialize(0L, 0L, 0L, inputSerializedData, i, z);
        }
    }
}
