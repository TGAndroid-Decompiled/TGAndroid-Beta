package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_feed {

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
        public ArrayList<d3c> items = new ArrayList<>();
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
            this.items = Vector.deserialize(inputSerializedData, new cld((byte) 22), z);
            this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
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
            this.categories = Vector.deserialize(inputSerializedData, new cld((byte) 23), z);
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
