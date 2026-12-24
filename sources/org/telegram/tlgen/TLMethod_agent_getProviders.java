package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_agent;
public class TLMethod_agent_getProviders extends TLMethod<TL_agent.Providers> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-837913581);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_agent.Providers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_agent.Providers.TLdeserialize(inputSerializedData, i, z);
    }
}
