package org.telegram.tgnet.tl;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_aicompose {

    public static class AiComposeTone extends TLObject {
        public long emoji_id;
        public String title;

        public static AiComposeTone TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (AiComposeTone) TLObject.TLdeserialize(AiComposeTone.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static AiComposeTone fromConstructor(int i) {
            if (i != -1683135468) {
                if (i != -805945687) {
                    return null;
                }
                return new TL_aiComposeTone();
            }
            return new TL_aiComposeToneDefault();
        }
    }

    public static class InputAiComposeTone extends TLObject {
        public static InputAiComposeTone TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (InputAiComposeTone) TLObject.TLdeserialize(InputAiComposeTone.class, fromConstructor(i), inputSerializedData, i, z);
        }

        public static boolean equals(InputAiComposeTone inputAiComposeTone, InputAiComposeTone inputAiComposeTone2) {
            if (inputAiComposeTone == null) {
                if (inputAiComposeTone2 == null) {
                    return true;
                }
            } else if (inputAiComposeTone2 != null) {
                if (inputAiComposeTone instanceof inputAiComposeToneDefault) {
                    if ((inputAiComposeTone2 instanceof inputAiComposeToneDefault) && TextUtils.equals(((inputAiComposeToneDefault) inputAiComposeTone).tone, ((inputAiComposeToneDefault) inputAiComposeTone2).tone)) {
                        return true;
                    }
                    return false;
                } else if (inputAiComposeTone instanceof inputAiComposeToneID) {
                    if (inputAiComposeTone2 instanceof inputAiComposeToneID) {
                        inputAiComposeToneID inputaicomposetoneid = (inputAiComposeToneID) inputAiComposeTone;
                        inputAiComposeToneID inputaicomposetoneid2 = (inputAiComposeToneID) inputAiComposeTone2;
                        if (inputaicomposetoneid.id == inputaicomposetoneid2.id && inputaicomposetoneid.access_hash == inputaicomposetoneid2.access_hash) {
                            return true;
                        }
                    }
                    return false;
                } else if (inputAiComposeTone instanceof inputAiComposeToneSlug) {
                    if ((inputAiComposeTone2 instanceof inputAiComposeToneSlug) && TextUtils.equals(((inputAiComposeToneSlug) inputAiComposeTone).slug, ((inputAiComposeToneSlug) inputAiComposeTone2).slug)) {
                        return true;
                    }
                    return false;
                } else if ((inputAiComposeTone instanceof inputAiComposeToneSingleUse) && (inputAiComposeTone2 instanceof inputAiComposeToneSingleUse) && TextUtils.equals(((inputAiComposeToneSingleUse) inputAiComposeTone).custom_prompt, ((inputAiComposeToneSingleUse) inputAiComposeTone2).custom_prompt)) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }

        public static InputAiComposeTone from(AiComposeTone aiComposeTone) {
            if (aiComposeTone instanceof TL_aiComposeTone) {
                inputAiComposeToneID inputaicomposetoneid = new inputAiComposeToneID();
                TL_aiComposeTone tL_aiComposeTone = (TL_aiComposeTone) aiComposeTone;
                inputaicomposetoneid.id = tL_aiComposeTone.id;
                inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
                return inputaicomposetoneid;
            } else if (aiComposeTone instanceof TL_aiComposeToneDefault) {
                inputAiComposeToneDefault inputaicomposetonedefault = new inputAiComposeToneDefault();
                inputaicomposetonedefault.tone = ((TL_aiComposeToneDefault) aiComposeTone).tone;
                return inputaicomposetonedefault;
            } else {
                return null;
            }
        }

        private static InputAiComposeTone fromConstructor(int i) {
            switch (i) {
                case 125026432:
                    return new inputAiComposeToneID();
                case 235681199:
                    return new inputAiComposeToneSingleUse();
                case 530584407:
                    return new inputAiComposeToneSlug();
                case 535407039:
                    return new inputAiComposeToneDefault();
                default:
                    return null;
            }
        }

        public static inputAiComposeToneDefault fromDefault(String str) {
            inputAiComposeToneDefault inputaicomposetonedefault = new inputAiComposeToneDefault();
            inputaicomposetonedefault.tone = str;
            return inputaicomposetonedefault;
        }
    }

    public static class TL_aiComposeTone extends AiComposeTone {
        public static final int constructor = -805945687;
        public long access_hash;
        public long author_id;
        public boolean creator;
        public j1c example_english;
        public int flags;
        public long id;
        public int installs_count;
        public String prompt;
        public String slug;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            TLObject tLObject;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.slug = inputSerializedData.readString(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.emoji_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.prompt = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.installs_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.author_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (-237623060 != readInt322) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                this.example_english = (j1c) TLObject.TLdeserialize("aiComposeToneExample", tLObject, inputSerializedData, readInt322, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-805945687);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.emoji_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.prompt);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.installs_count);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.author_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.example_english.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_aiComposeToneDefault extends AiComposeTone {
        public static final int constructor = -1683135468;
        public String tone;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.tone = inputSerializedData.readString(z);
            this.emoji_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1683135468);
            outputSerializedData.writeString(this.tone);
            outputSerializedData.writeInt64(this.emoji_id);
            outputSerializedData.writeString(this.title);
        }
    }

    public static class TL_tones extends Tones {
        public static final int constructor = 1822232318;
        public long hash;
        public ArrayList<AiComposeTone> tones = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.tones = Vector.deserialize(inputSerializedData, new cld((byte) 20), z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1822232318);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.tones);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class Tones extends TLObject {
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static Tones TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (Tones) TLObject.TLdeserialize(Tones.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static Tones fromConstructor(int i) {
            if (i != -1040948989) {
                if (i != 1822232318) {
                    return null;
                }
                return new TL_tones();
            }
            return new TL_tonesNotModified();
        }
    }

    public static class inputAiComposeToneDefault extends InputAiComposeTone {
        public static final int constructor = 535407039;
        public String tone;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.tone = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(535407039);
            outputSerializedData.writeString(this.tone);
        }
    }

    public static class inputAiComposeToneID extends InputAiComposeTone {
        public static final int constructor = 125026432;
        public long access_hash;
        public long id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(125026432);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
        }
    }

    public static class inputAiComposeToneSingleUse extends InputAiComposeTone {
        public static final int constructor = 235681199;
        public String custom_prompt;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.custom_prompt = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(235681199);
            outputSerializedData.writeString(this.custom_prompt);
        }
    }

    public static class inputAiComposeToneSlug extends InputAiComposeTone {
        public static final int constructor = 530584407;
        public String slug;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.slug = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(530584407);
            outputSerializedData.writeString(this.slug);
        }
    }

    public static class TL_tonesNotModified extends Tones {
        public static final int constructor = -1040948989;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1040948989);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }
}
