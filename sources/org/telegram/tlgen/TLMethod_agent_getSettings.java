package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_agent;
public class TLMethod_agent_getSettings extends TLMethod<TL_agent.settings> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-82864297);
    }

    @Override
    public TL_agent.settings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_agent.settings.TLdeserialize(inputSerializedData, i, z);
    }
}
