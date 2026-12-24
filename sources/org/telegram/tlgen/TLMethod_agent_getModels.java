package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_agent;
public class TLMethod_agent_getModels extends TLMethod<TL_agent.TL_models> {
    private int flags;
    public int limit;
    public String offset;
    public String provider;
    public String query;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-388683502);
        int i = this.flags;
        boolean z2 = false;
        if (this.query != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.offset != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.provider);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.offset);
        }
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_agent.TL_models deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_agent.TL_models.TLdeserialize(inputSerializedData, i, z);
    }
}
