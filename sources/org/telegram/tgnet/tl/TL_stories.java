package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_stories {

    public static class Boost extends TLObject {
        public static final long NO_USER_ID = -1;
        public int date;
        public int expires;
        public int flags;
        public boolean gift;
        public boolean giveaway;
        public int giveaway_msg_id;
        public String id;
        public int multiplier;
        public long stars;
        public boolean unclaimed;
        public String used_gift_slug;
        public long user_id = -1;

        public static Boost TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_boost_layer186;
            if (i != 706514033) {
                if (i != 1262359766) {
                    tL_boost_layer186 = null;
                } else {
                    tL_boost_layer186 = new TL_boost();
                }
            } else {
                tL_boost_layer186 = new TL_boost_layer186();
            }
            return (Boost) TLObject.TLdeserialize(Boost.class, tL_boost_layer186, inputSerializedData, i, z);
        }
    }

    public static abstract class StoryItem extends TLObject {
        public ArrayList<Integer> albums;
        public String attachPath;
        public String caption;
        public boolean close_friends;
        public boolean contacts;
        public int date;
        public String detectedLng;
        public long dialogId;
        public boolean edited;
        public int expire_date;
        public int fileReference;
        public String firstFramePath;
        public int flags;
        public ukc from_id;
        public quc fwd_from;
        public int id;
        public boolean isPublic;
        public boolean justUploaded;
        public long lastUpdateTime;
        public TLRPC.MessageMedia media;
        public int messageId;
        public int messageType;
        public boolean min;
        public TLRPC.Document music;
        public boolean noforwards;
        public boolean out;
        public vjb parsedPrivacy;
        public boolean pinned;
        public boolean selected_contacts;
        public int sent_paid_reaction_count;
        public TLRPC.Reaction sent_reaction;
        public boolean translated;
        public String translatedLng;
        public TLRPC.TL_textWithEntities translatedText;
        public vuc views;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public ArrayList<mdc> media_areas = new ArrayList<>();
        public ArrayList<cnc> privacy = new ArrayList<>();

        public static StoryItem TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_storyItem_layer174;
            switch (i) {
                case -1352440415:
                    tL_storyItem_layer174 = new TL_storyItem_layer174();
                    break;
                case -302947087:
                    tL_storyItem_layer174 = new TL_storyItem_layer223();
                    break;
                case -5388013:
                    tL_storyItem_layer174 = new TL_storyItemSkipped();
                    break;
                case 379894076:
                    tL_storyItem_layer174 = new TL_storyItem_layer239();
                    break;
                case 1153718222:
                    tL_storyItem_layer174 = new TL_storyItem_layer166();
                    break;
                case 1374088783:
                    tL_storyItem_layer174 = new TL_storyItemDeleted();
                    break;
                case 1403123953:
                    tL_storyItem_layer174 = new TL_storyItem();
                    break;
                case 1445635639:
                    tL_storyItem_layer174 = new TL_storyItem_layer160();
                    break;
                case 2041735716:
                    tL_storyItem_layer174 = new TL_storyItem_layer210();
                    break;
                default:
                    tL_storyItem_layer174 = null;
                    break;
            }
            return (StoryItem) TLObject.TLdeserialize(StoryItem.class, tL_storyItem_layer174, inputSerializedData, i, z);
        }
    }

    public static class StoryReaction extends TLObject {
        public TLRPC.Message message;
        public ukc peer_id;
        public StoryItem story;

        public static StoryReaction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_storyReactionPublicForward;
            if (i != -1146411453) {
                if (i != -808644845) {
                    if (i != 1620104917) {
                        tL_storyReactionPublicForward = null;
                    } else {
                        tL_storyReactionPublicForward = new TL_storyReaction();
                    }
                } else {
                    tL_storyReactionPublicForward = new TL_storyReactionPublicRepost();
                }
            } else {
                tL_storyReactionPublicForward = new TL_storyReactionPublicForward();
            }
            return (StoryReaction) TLObject.TLdeserialize(StoryReaction.class, tL_storyReactionPublicForward, inputSerializedData, i, z);
        }
    }

    public static class TL_boost extends Boost {
        public static final int constructor = 1262359766;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.gift = TLObject.hasFlag(readInt32, 2);
            this.giveaway = TLObject.hasFlag(this.flags, 4);
            this.unclaimed = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.giveaway_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.expires = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.used_gift_slug = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.multiplier = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.stars = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1262359766);
            int flag = TLObject.setFlag(this.flags, 2, this.gift);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.giveaway);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.unclaimed);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.giveaway_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expires);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.used_gift_slug);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.multiplier);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt64(this.stars);
            }
        }
    }

    public static class TL_boost_layer186 extends TL_boost {
        public static final int constructor = 706514033;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.gift = TLObject.hasFlag(readInt32, 2);
            this.giveaway = TLObject.hasFlag(this.flags, 4);
            this.unclaimed = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.giveaway_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.expires = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.used_gift_slug = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.multiplier = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(706514033);
            int flag = TLObject.setFlag(this.flags, 2, this.gift);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.giveaway);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.unclaimed);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.giveaway_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expires);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.used_gift_slug);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.multiplier);
            }
        }
    }

    public static class TL_geoPointAddress extends TLObject {
        public static final int constructor = -565420653;
        public String city;
        public String country_iso2;
        public int flags;
        public String state;
        public String street;

        public static TL_geoPointAddress TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_geoPointAddress tL_geoPointAddress;
            if (-565420653 != i) {
                tL_geoPointAddress = null;
            } else {
                tL_geoPointAddress = new TL_geoPointAddress();
            }
            return (TL_geoPointAddress) TLObject.TLdeserialize(TL_geoPointAddress.class, tL_geoPointAddress, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.country_iso2 = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.state = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.city = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.street = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-565420653);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.country_iso2);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.state);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.city);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.street);
            }
        }

        public String toString() {
            String str;
            String str2;
            StringBuilder sb = new StringBuilder("geo{country=");
            sb.append(this.country_iso2);
            sb.append(", ");
            String str3 = "";
            if (this.state == null) {
                str = "";
            } else {
                str = h50.k(new StringBuilder("state="), this.state, ", ");
            }
            sb.append(str);
            if (this.city == null) {
                str2 = "";
            } else {
                str2 = h50.k(new StringBuilder("city="), this.city, ", ");
            }
            sb.append(str2);
            if (this.street != null) {
                str3 = "street=" + this.street;
            }
            return h50.k(sb, str3, "}");
        }
    }

    public static class TL_mediaAreaWeather2 extends mdc {
        public static final int constructor = -2057362882;
        public String emoji;
        private int flags;
        public int temperature_c;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.dark = TLObject.hasFlag(readInt32, 1);
            this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.emoji = inputSerializedData.readString(z);
            this.temperature_c = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2057362882);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.coordinates.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.emoji);
            outputSerializedData.writeInt32(this.temperature_c);
        }
    }

    public static class TL_mediaAreaWeatherOld extends mdc {
        public static final int constructor = 1132918857;
        public String emoji;
        private int flags;
        public double temperature_c;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.dark = TLObject.hasFlag(readInt32, 1);
            this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.emoji = inputSerializedData.readString(z);
            this.temperature_c = inputSerializedData.readDouble(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1132918857);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.coordinates.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.emoji);
            outputSerializedData.writeDouble(this.temperature_c);
        }
    }

    public static class TL_peerStories_layer162 extends glc {
        public static final int constructor = -2045664768;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            long readInt64 = inputSerializedData.readInt64(z);
            ?? tLObject = new TLObject();
            this.peer = tLObject;
            tLObject.user_id = readInt64;
            if (TLObject.hasFlag(this.flags, 1)) {
                this.max_read_id = inputSerializedData.readInt32(z);
            }
            this.stories = Vector.deserialize(inputSerializedData, new rfe((byte) 18), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2045664768);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.max_read_id);
            }
            Vector.serialize(outputSerializedData, this.stories);
        }
    }

    public static class TL_storyItem extends StoryItem {
        public static final int constructor = 1403123953;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.albums = Vector.deserializeInt(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2097152)) {
                this.sent_paid_reaction_count = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1403123953);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            if (this.albums != null) {
                z = true;
            } else {
                z = false;
            }
            int flag10 = TLObject.setFlag(flag9, 524288, z);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16384)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                Vector.serializeInt(outputSerializedData, this.albums);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.music.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2097152)) {
                outputSerializedData.writeInt32(this.sent_paid_reaction_count);
            }
        }
    }

    public static class TL_storyItemDeleted extends StoryItem {
        public static final int constructor = 1374088783;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1374088783);
            outputSerializedData.writeInt32(this.id);
        }
    }

    public static class TL_storyItemSkipped extends StoryItem {
        public static final int constructor = -5388013;
        public boolean live;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.close_friends = TLObject.hasFlag(readInt32, 256);
            this.live = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.expire_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-5388013);
            int flag = TLObject.setFlag(this.flags, 256, this.close_friends);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 512, this.live);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expire_date);
        }
    }

    public static class TL_storyItem_layer160 extends TL_storyItem {
        public static final int constructor = 1445635639;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1445635639);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_storyItem_layer166 extends TL_storyItem {
        public static final int constructor = 1153718222;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1153718222);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16384)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_storyItem_layer174 extends TL_storyItem {
        public static final int constructor = -1352440415;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1352440415);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16384)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_storyItem_layer210 extends TL_storyItem {
        public static final int constructor = 2041735716;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2041735716);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16384)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_storyItem_layer223 extends TL_storyItem {
        public static final int constructor = -302947087;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.albums = Vector.deserializeInt(inputSerializedData, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-302947087);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            if (this.albums != null) {
                z = true;
            } else {
                z = false;
            }
            int flag10 = TLObject.setFlag(flag9, 524288, z);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16384)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                Vector.serializeInt(outputSerializedData, this.albums);
            }
        }
    }

    public static class TL_storyItem_layer239 extends TL_storyItem {
        public static final int constructor = 379894076;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, 4096);
            this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.albums = Vector.deserializeInt(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(379894076);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            if (this.albums != null) {
                z = true;
            } else {
                z = false;
            }
            int flag10 = TLObject.setFlag(flag9, 524288, z);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16384)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                Vector.serializeInt(outputSerializedData, this.albums);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.music.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_storyReaction extends StoryReaction {
        public static final int constructor = 1620104917;
        public int date;
        public TLRPC.Reaction reaction;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1620104917);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.reaction.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_storyReactionPublicForward extends StoryReaction {
        public static final int constructor = -1146411453;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1146411453);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_storyReactionPublicRepost extends StoryReaction {
        public static final int constructor = -808644845;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            StoryItem TLdeserialize = StoryItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.story = TLdeserialize;
            if (TLdeserialize != null) {
                TLdeserialize.dialogId = gj3.n(this.peer_id);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-808644845);
            this.peer_id.serializeToStream(outputSerializedData);
            this.story.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_storyViewsList_layer167 extends skd {
        public static final int constructor = 1189722604;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.count = inputSerializedData.readInt32(z);
            this.reactions_count = inputSerializedData.readInt32(z);
            this.views = Vector.deserialize(inputSerializedData, new rfe((byte) 21), z);
            this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1189722604);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.reactions_count);
            Vector.serialize(outputSerializedData, this.views);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
        }
    }
}
