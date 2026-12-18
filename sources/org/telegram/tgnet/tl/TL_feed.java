package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_feed {

    public static abstract class FeedItem extends TLObject {
        public static FeedItem TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_feedItemMessageGroup;
            if (i != 1697598577) {
                if (i != 1810307195) {
                    if (i != 2121511845) {
                        tL_feedItemMessageGroup = null;
                    } else {
                        tL_feedItemMessageGroup = new TL_feedItemMessage();
                    }
                } else {
                    tL_feedItemMessageGroup = new TL_feedItemInterestCategories();
                }
            } else {
                tL_feedItemMessageGroup = new TL_feedItemMessageGroup();
            }
            return (FeedItem) TLObject.TLdeserialize(FeedItem.class, tL_feedItemMessageGroup, inputSerializedData, i, z);
        }
    }

    public static abstract class FeedMessages extends TLObject {
        public static FeedMessages TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_feedMessages;
            if (i != -1250931436) {
                if (i != -945711390) {
                    tL_feedMessages = null;
                } else {
                    tL_feedMessages = new TL_feedMessagesNotModified();
                }
            } else {
                tL_feedMessages = new TL_feedMessages();
            }
            return (FeedMessages) TLObject.TLdeserialize(FeedMessages.class, tL_feedMessages, inputSerializedData, i, z);
        }
    }

    public static class FeedPosition extends TLObject {
        public static final int constructor = 1348066419;
        public int date;
        public int id;
        public TLRPC.Peer peer;

        public static FeedPosition TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            FeedPosition feedPosition;
            if (i != 1348066419) {
                feedPosition = null;
            } else {
                feedPosition = new FeedPosition();
            }
            return (FeedPosition) TLObject.TLdeserialize(FeedPosition.class, feedPosition, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.date = inputSerializedData.readInt32(z);
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1348066419);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
        }
    }

    public static class FeedSettings extends TLObject {
        public static final int constructor = 1913803262;
        public boolean exclude_archive;
        public boolean expanded_view;
        public ArrayList<Integer> filter_ids = new ArrayList<>();
        public int flags;
        public ArrayList<String> for_you_do_not_translate_langs;
        public String for_you_translate_to_lang;
        public boolean open_added;

        public static FeedSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            FeedSettings feedSettings;
            if (i != 1913803262) {
                feedSettings = null;
            } else {
                feedSettings = new FeedSettings();
            }
            return (FeedSettings) TLObject.TLdeserialize(FeedSettings.class, feedSettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.exclude_archive = TLObject.hasFlag(readInt32, 1);
            this.open_added = TLObject.hasFlag(this.flags, 2);
            this.expanded_view = TLObject.hasFlag(this.flags, 16);
            this.filter_ids = Vector.deserializeInt(inputSerializedData, z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.for_you_translate_to_lang = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.for_you_do_not_translate_langs = Vector.deserializeString(inputSerializedData, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1913803262);
            boolean z2 = true;
            int flag = TLObject.setFlag(this.flags, 1, this.exclude_archive);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.open_added);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.expanded_view);
            this.flags = flag3;
            if (this.for_you_translate_to_lang != null) {
                z = true;
            } else {
                z = false;
            }
            int flag4 = TLObject.setFlag(flag3, 4, z);
            this.flags = flag4;
            if (this.for_you_do_not_translate_langs == null) {
                z2 = false;
            }
            int flag5 = TLObject.setFlag(flag4, 8, z2);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            Vector.serializeInt(outputSerializedData, this.filter_ids);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.for_you_translate_to_lang);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serializeString(outputSerializedData, this.for_you_do_not_translate_langs);
            }
        }
    }

    public static class FeedSourcesSettings extends TLObject {
        public static final int constructor = 333913276;
        public boolean exclude_archive;
        public ArrayList<Integer> filter_ids;
        public int flags;

        public static FeedSourcesSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            FeedSourcesSettings feedSourcesSettings;
            if (i != 333913276) {
                feedSourcesSettings = null;
            } else {
                feedSourcesSettings = new FeedSourcesSettings();
            }
            return (FeedSourcesSettings) TLObject.TLdeserialize(FeedSourcesSettings.class, feedSourcesSettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.exclude_archive = TLObject.hasFlag(readInt32, 1);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.filter_ids = Vector.deserializeInt(inputSerializedData, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(333913276);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.exclude_archive);
            this.flags = flag;
            if (this.filter_ids == null) {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serializeInt(outputSerializedData, this.filter_ids);
            }
        }
    }

    public static class ForYouFeed extends TLObject {
        public static final int constructor = -1096716611;
        public int flags;
        public long recommendation_id;
        public ArrayList<FeedItem> items = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static ForYouFeed TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            ForYouFeed forYouFeed;
            if (i != -1096716611) {
                forYouFeed = null;
            } else {
                forYouFeed = new ForYouFeed();
            }
            return (ForYouFeed) TLObject.TLdeserialize(ForYouFeed.class, forYouFeed, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.items = Vector.deserialize(inputSerializedData, new uzb((byte) 15), z);
            this.chats = Vector.deserialize(inputSerializedData, new gzb((byte) 12), z);
            this.users = Vector.deserialize(inputSerializedData, new gzb((byte) 5), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.recommendation_id = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1096716611);
            outputSerializedData.writeInt32(this.flags);
            Vector.serialize(outputSerializedData, this.items);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.recommendation_id);
            }
        }
    }

    public static class HiddenChannel extends TLObject {
        public static final int constructor = -1310347068;
        public int hidden_at;
        public TLRPC.Peer peer;

        public static HiddenChannel TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            HiddenChannel hiddenChannel;
            if (i != -1310347068) {
                hiddenChannel = null;
            } else {
                hiddenChannel = new HiddenChannel();
            }
            return (HiddenChannel) TLObject.TLdeserialize(HiddenChannel.class, hiddenChannel, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.hidden_at = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1310347068);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.hidden_at);
        }
    }

    public static class HiddenChannels extends TLObject {
        public static final int constructor = 173820154;
        public int count;
        public String next_offset;
        public ArrayList<HiddenChannel> items = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static HiddenChannels TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            HiddenChannels hiddenChannels;
            if (i != 173820154) {
                hiddenChannels = null;
            } else {
                hiddenChannels = new HiddenChannels();
            }
            return (HiddenChannels) TLObject.TLdeserialize(HiddenChannels.class, hiddenChannels, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.count = inputSerializedData.readInt32(z);
            this.items = Vector.deserialize(inputSerializedData, new uzb((byte) 16), z);
            this.chats = Vector.deserialize(inputSerializedData, new gzb((byte) 12), z);
            this.users = Vector.deserialize(inputSerializedData, new gzb((byte) 5), z);
            this.next_offset = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(173820154);
            outputSerializedData.writeInt32(this.count);
            Vector.serialize(outputSerializedData, this.items);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
            outputSerializedData.writeString(this.next_offset);
        }
    }

    public static abstract class InputFeedPost extends TLObject {
    }

    public static abstract class InterestCategories extends TLObject {
        public static InterestCategories TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_interestCategories;
            if (i != -323604576) {
                if (i != 2043617685) {
                    tL_interestCategories = null;
                } else {
                    tL_interestCategories = new TL_interestCategoriesNotModified();
                }
            } else {
                tL_interestCategories = new TL_interestCategories();
            }
            return (InterestCategories) TLObject.TLdeserialize(InterestCategories.class, tL_interestCategories, inputSerializedData, i, z);
        }
    }

    public static class InterestCategory extends TLObject {
        public static final int constructor = 1816553187;
        public String emoji;
        public long emoji_document_id;
        public int flags;
        public int id;
        public String title;

        public static InterestCategory TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            InterestCategory interestCategory;
            if (i != 1816553187) {
                interestCategory = null;
            } else {
                interestCategory = new InterestCategory();
            }
            return (InterestCategory) TLObject.TLdeserialize(InterestCategory.class, interestCategory, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.emoji = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.emoji_document_id = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1816553187);
            int i = this.flags;
            boolean z2 = false;
            if (this.emoji != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.emoji_document_id != 0) {
                z2 = true;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.emoji);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.emoji_document_id);
            }
        }
    }

    public static class TL_feedItemInterestCategories extends FeedItem {
        public static final int constructor = 1810307195;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1810307195);
        }
    }

    public static class TL_feedItemMessage extends FeedItem {
        public static final int constructor = 2121511845;
        public TLRPC.Message message;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2121511845);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_feedItemMessageGroup extends FeedItem {
        public static final int constructor = 1697598577;
        public ArrayList<TLRPC.Message> messages = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.messages = Vector.deserialize(inputSerializedData, new rzb((byte) 2), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1697598577);
            Vector.serialize(outputSerializedData, this.messages);
        }
    }

    public static class TL_feedMessages extends FeedMessages {
        public static final int constructor = -1250931436;
        public int flags;
        public FeedPosition max_position;
        public FeedPosition min_position;
        public FeedPosition read_max_position;
        public FeedSettings settings;
        public ArrayList<TLRPC.Message> messages = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.settings = FeedSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.max_position = FeedPosition.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.min_position = FeedPosition.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.read_max_position = FeedPosition.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.messages = Vector.deserialize(inputSerializedData, new rzb((byte) 2), z);
            this.chats = Vector.deserialize(inputSerializedData, new gzb((byte) 12), z);
            this.users = Vector.deserialize(inputSerializedData, new gzb((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            outputSerializedData.writeInt32(-1250931436);
            int i = this.flags;
            boolean z3 = false;
            if (this.max_position != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.min_position != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            if (this.read_max_position != null) {
                z3 = true;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z3);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.max_position.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.min_position.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.read_max_position.serializeToStream(outputSerializedData);
            }
            Vector.serialize(outputSerializedData, this.messages);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_feedMessagesNotModified extends FeedMessages {
        public static final int constructor = -945711390;
        public FeedSettings settings;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.settings = FeedSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-945711390);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_inputFeedPost extends InputFeedPost {
        public static final int constructor = -2046282663;
        public int msg_id;
        public TLRPC.InputPeer peer;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2046282663);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
        }
    }

    public static class TL_inputFeedPostText extends InputFeedPost {
        public static final int constructor = -339947570;
        public TLRPC.TL_textWithEntities text;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-339947570);
            this.text.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_interestCategories extends InterestCategories {
        public static final int constructor = -323604576;
        public ArrayList<InterestCategory> categories = new ArrayList<>();
        public ArrayList<Integer> selected = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.categories = Vector.deserialize(inputSerializedData, new uzb((byte) 17), z);
            this.selected = Vector.deserializeInt(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-323604576);
            Vector.serialize(outputSerializedData, this.categories);
            Vector.serializeInt(outputSerializedData, this.selected);
        }
    }

    public static class TL_interestCategoriesNotModified extends InterestCategories {
        public static final int constructor = 2043617685;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2043617685);
        }
    }

    public static class TL_feed_dislikePost extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 1299191644;
        public int msg_id;
        public TLRPC.InputPeer peer;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1299191644);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_getFeed extends TLMethod<FeedMessages> {
        public static final int constructor = -1679650959;
        public int add_offset;
        public int filter_id;
        public int flags;
        public long hash;
        public int limit;
        public FeedPosition max_position;
        public FeedPosition min_position;
        public FeedPosition offset_position;
        public boolean offset_to_max_read;
        public FeedSourcesSettings settings;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            outputSerializedData.writeInt32(-1679650959);
            int flag = TLObject.setFlag(this.flags, 8, this.offset_to_max_read);
            this.flags = flag;
            boolean z4 = false;
            if (this.offset_position != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 1, z);
            this.flags = flag2;
            if (this.max_position != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 2, z2);
            this.flags = flag3;
            if (this.min_position != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 4, z3);
            this.flags = flag4;
            if (this.settings != null) {
                z4 = true;
            }
            int flag5 = TLObject.setFlag(flag4, 16, z4);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32(this.filter_id);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.settings.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.offset_position.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.add_offset);
            outputSerializedData.writeInt32(this.limit);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.max_position.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.min_position.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt64(this.hash);
        }

        @Override
        public FeedMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return FeedMessages.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_getForYou extends TLMethod<ForYouFeed> {
        public static final int constructor = 867755499;
        public int limit;
        public String query;
        public boolean refresh;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(867755499);
            if (this.query != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(TLObject.setFlag(0, 1, z), 2, this.refresh);
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.query);
            }
            outputSerializedData.writeInt32(this.limit);
        }

        @Override
        public ForYouFeed deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return ForYouFeed.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_getHiddenChannels extends TLMethod<HiddenChannels> {
        public static final int constructor = -310642645;
        public int flags;
        public int limit;
        public String offset = "";
        public String query;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-310642645);
            int i = this.flags;
            if (this.query != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.query);
            }
            outputSerializedData.writeString(this.offset);
            outputSerializedData.writeInt32(this.limit);
        }

        @Override
        public HiddenChannels deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return HiddenChannels.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_getInterestCategories extends TLMethod<InterestCategories> {
        public static final int constructor = -1166402118;
        public long hash;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1166402118);
            outputSerializedData.writeInt64(this.hash);
        }

        @Override
        public InterestCategories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return InterestCategories.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_getSettings extends TLMethod<FeedSettings> {
        public static final int constructor = -935281209;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-935281209);
        }

        @Override
        public FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return FeedSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_getSponsoredMessages extends TLMethod<TLRPC.messages_SponsoredMessages> {
        public static final int constructor = -2018568492;
        public int flags;
        public boolean for_you;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2018568492);
            int flag = TLObject.setFlag(this.flags, 1, this.for_you);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
        }

        @Override
        public TLRPC.messages_SponsoredMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.messages_SponsoredMessages.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_likePost extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 457925246;
        public int msg_id;
        public TLRPC.InputPeer peer;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(457925246);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_readFeed extends TLMethod<TLRPC.Updates> {
        public static final int constructor = -1271479809;
        public int filter_id;
        public FeedPosition max_position;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1271479809);
            outputSerializedData.writeInt32(this.filter_id);
            this.max_position.serializeToStream(outputSerializedData);
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_setChannelHidden extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 513165041;
        public TLRPC.InputChannel channel;
        public boolean hidden;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(513165041);
            this.channel.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.hidden);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_setExpandedView extends TLMethod<FeedSettings> {
        public static final int constructor = -795084361;
        public boolean expanded_view;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-795084361);
            outputSerializedData.writeBool(this.expanded_view);
        }

        @Override
        public FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return FeedSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_setForYouSettings extends TLMethod<FeedSettings> {
        public static final int constructor = -567868313;
        public ArrayList<String> do_not_translate_langs;
        public int flags;
        public String translate_to_lang;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-567868313);
            int i = this.flags;
            boolean z2 = false;
            if (this.translate_to_lang != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.do_not_translate_langs != null) {
                z2 = true;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.translate_to_lang);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serializeString(outputSerializedData, this.do_not_translate_langs);
            }
        }

        @Override
        public FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return FeedSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_setInterestCategories extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -1624680228;
        public ArrayList<Integer> category_ids = new ArrayList<>();

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1624680228);
            Vector.serializeInt(outputSerializedData, this.category_ids);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_setSelectedTab extends TLMethod<FeedSettings> {
        public static final int constructor = -64824360;
        public boolean open_added;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-64824360);
            outputSerializedData.writeBool(this.open_added);
        }

        @Override
        public FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return FeedSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_feed_translatePosts extends TLMethod<TLRPC.TL_messages_translateResult> {
        public static final int constructor = -422086306;
        public ArrayList<InputFeedPost> posts = new ArrayList<>();
        public String to_lang;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-422086306);
            Vector.serialize(outputSerializedData, this.posts);
            outputSerializedData.writeString(this.to_lang);
        }

        @Override
        public TLRPC.TL_messages_translateResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_messages_translateResult.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
