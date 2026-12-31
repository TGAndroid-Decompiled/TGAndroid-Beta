package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public class TL_iv {

    public static class TL_pageFull_layer67 extends mmc {
        public static final int constructor = -677274263;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-677274263);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    public static class TL_pageFull_layer82 extends mmc {
        public static final int constructor = 1433323434;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1433323434);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    public static class TL_pagePart_layer67 extends TL_pagePart_layer82 {
        public static final int constructor = -1913754556;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.part = true;
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1913754556);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    public static class TL_pagePart_layer82 extends mmc {
        public static final int constructor = -1908433218;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.part = true;
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1908433218);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    public static class pageBlockList_layer82 extends dlc {
        public static final int constructor = 978896884;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ordered = inputSerializedData.readBool(z);
            int i = 0;
            ArrayList deserialize = Vector.deserialize(inputSerializedData, new gp9((byte) 0), z);
            int size = deserialize.size();
            while (i < size) {
                Object obj = deserialize.get(i);
                i++;
                ?? tLObject = new TLObject();
                tLObject.text = (urc) obj;
                this.items.add(tLObject);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(978896884);
            outputSerializedData.writeBool(this.ordered);
            ArrayList arrayList = new ArrayList(this.items.size());
            ArrayList<zlc> arrayList2 = this.items;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                zlc zlcVar = arrayList2.get(i);
                i++;
                zlc zlcVar2 = zlcVar;
                if (zlcVar2 instanceof cmc) {
                    arrayList.add(((cmc) zlcVar2).text);
                }
            }
            Vector.serialize(outputSerializedData, arrayList);
        }
    }

    public static class textButton extends urc implements TL_keyboard.KeyboardButtonProto {
        public static final int constructor = -1345872682;
        public int flags;
        public src style;
        public TL_keyboard.InlineButtonType type;

        @Override
        public final byte[] getData() {
            return loa.b(this);
        }

        @Override
        public String getText() {
            urc urcVar = this.text;
            if (urcVar instanceof ssc) {
                return ((ssc) urcVar).text_plain;
            }
            return null;
        }

        @Override
        public TL_keyboard.ButtonTypeProto getType() {
            return this.type;
        }

        @Override
        public final String getUrl() {
            return loa.c(this);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            TLObject tLObject;
            this.flags = inputSerializedData.readInt32(z);
            this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.type = TL_keyboard.InlineButtonType.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                int readInt32 = inputSerializedData.readInt32(z);
                if (63312061 != readInt32) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                this.style = (src) TLObject.TLdeserialize("richButtonStyle", tLObject, inputSerializedData, readInt32, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1345872682);
            int i = this.flags;
            if (this.style != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.text.serializeToStream(outputSerializedData);
            this.type.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.style.serializeToStream(outputSerializedData);
            }
        }
    }
}
