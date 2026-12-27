package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TL_masks {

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
}
