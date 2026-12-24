package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_masks {

    public static abstract class InputMask extends TLObject {
        public static InputMask TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (InputMask) TLObject.TLdeserialize(InputMask.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static InputMask fromConstructor(int i) {
            if (i != -1054690856) {
                if (i != -880843755) {
                    return null;
                }
                return new inputMaskSlug();
            }
            return new inputMaskID();
        }
    }

    public static abstract class InstalledMasks extends TLObject {
        public static InstalledMasks TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (InstalledMasks) TLObject.TLdeserialize(InstalledMasks.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static InstalledMasks fromConstructor(int i) {
            if (i != -1734910724) {
                if (i != -766243574) {
                    return null;
                }
                return new masksNotModified();
            }
            return new masks();
        }
    }

    public static class inputMaskID extends InputMask {
        public static final int constructor = -1054690856;
        public long access_hash;
        public long id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1054690856);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
        }
    }

    public static class inputMaskSlug extends InputMask {
        public static final int constructor = -880843755;
        public String slug;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.slug = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-880843755);
            outputSerializedData.writeString(this.slug);
        }
    }

    public static class mask extends TLObject {
        public static final int constructor = 1988928996;
        public long access_hash;
        public long hash;
        public long id;
        public TLRPC.Document preview;
        public String slug;
        public String title;
        public ArrayList<maskVariant> variants = new ArrayList<>();

        public static mask TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            mask maskVar;
            if (i == 1988928996) {
                maskVar = new mask();
            } else {
                maskVar = null;
            }
            return (mask) TLObject.TLdeserialize(mask.class, maskVar, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.slug = inputSerializedData.readString(z);
            this.title = inputSerializedData.readString(z);
            this.preview = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.variants = Vector.deserialize(inputSerializedData, new x1c((byte) 6), z);
            this.hash = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1988928996);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeString(this.title);
            this.preview.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.variants);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class maskModel extends TLObject {
        public static final int constructor = 1560680601;
        public TLRPC.Document document;
        public String name;

        public static maskModel TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            maskModel maskmodel;
            if (i == 1560680601) {
                maskmodel = new maskModel();
            } else {
                maskmodel = null;
            }
            return (maskModel) TLObject.TLdeserialize(maskModel.class, maskmodel, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.name = inputSerializedData.readString(z);
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1560680601);
            outputSerializedData.writeString(this.name);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    public static class maskVariant extends TLObject {
        public static final int constructor = 1698417445;
        public TLRPC.Document document;
        public long id;
        public String platform;

        public static maskVariant TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            maskVariant maskvariant;
            if (i == 1698417445) {
                maskvariant = new maskVariant();
            } else {
                maskvariant = null;
            }
            return (maskVariant) TLObject.TLdeserialize(maskVariant.class, maskvariant, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.platform = inputSerializedData.readString(z);
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1698417445);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.platform);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    public static class masks extends InstalledMasks {
        public static final int constructor = -1734910724;
        public long hash;
        public ArrayList<mask> masks = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.masks = Vector.deserialize(inputSerializedData, new x1c((byte) 7), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1734910724);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.masks);
        }
    }

    public static class masksNotModified extends InstalledMasks {
        public static final int constructor = -766243574;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-766243574);
        }
    }
}
