package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TL_map {

    public static class mapIndex extends TLObject {
        public static final int constructor = 1567563288;
        public TLRPC.Document glyphs;
        public TLRPC.Document index;
        public TLRPC.Document style;

        public static mapIndex TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            mapIndex mapindex;
            if (i == 1567563288) {
                mapindex = new mapIndex();
            } else {
                mapindex = null;
            }
            return (mapIndex) TLObject.TLdeserialize(mapIndex.class, mapindex, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.index = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.style = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.glyphs = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1567563288);
            this.index.serializeToStream(outputSerializedData);
            this.style.serializeToStream(outputSerializedData);
            this.glyphs.serializeToStream(outputSerializedData);
        }
    }
}
