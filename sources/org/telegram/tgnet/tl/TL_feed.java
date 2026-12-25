package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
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
            this.items = Vector.deserialize(inputSerializedData, new q0c((byte) 23), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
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
            this.items = Vector.deserialize(inputSerializedData, new q0c((byte) 24), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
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
            this.messages = Vector.deserialize(inputSerializedData, new m0c((byte) 15), z);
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
            this.messages = Vector.deserialize(inputSerializedData, new m0c((byte) 15), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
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
            this.categories = Vector.deserialize(inputSerializedData, new q0c((byte) 25), z);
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
}
