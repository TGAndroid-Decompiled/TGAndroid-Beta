package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class TL_phone {

    public static class TL_phoneCallProtocol_layer110 extends vlc {
        public static final int constructor = -1564789301;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.udp_p2p = TLObject.hasFlag(readInt32, 1);
            this.udp_reflector = TLObject.hasFlag(this.flags, 2);
            this.min_layer = inputSerializedData.readInt32(z);
            this.max_layer = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1564789301);
            int flag = TLObject.setFlag(this.flags, 1, this.udp_p2p);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.udp_reflector);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.min_layer);
            outputSerializedData.writeInt32(this.max_layer);
        }
    }

    public static class groupCallDonor extends TLObject {
        public static final int constructor = -297595771;
        public boolean anonymous;
        public int flags;
        public boolean my;
        public ukc peer_id;
        public long stars;
        public boolean top;

        public static groupCallDonor TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            groupCallDonor groupcalldonor;
            if (i == -297595771) {
                groupcalldonor = new groupCallDonor();
            } else {
                groupcalldonor = null;
            }
            return (groupCallDonor) TLObject.TLdeserialize(groupCallDonor.class, groupcalldonor, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.top = TLObject.hasFlag(readInt32, 1);
            this.my = TLObject.hasFlag(this.flags, 2);
            this.anonymous = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.stars = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-297595771);
            int flag = TLObject.setFlag(this.flags, 1, this.top);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.my);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.anonymous);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.peer_id.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt64(this.stars);
        }
    }
}
