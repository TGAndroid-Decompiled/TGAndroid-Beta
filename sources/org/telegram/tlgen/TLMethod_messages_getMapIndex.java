package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_map;
public class TLMethod_messages_getMapIndex extends TLMethod<TL_map.mapIndex> {
    public int version;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1230682608);
        outputSerializedData.writeInt32(this.version);
    }

    @Override
    public TL_map.mapIndex deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_map.mapIndex.TLdeserialize(inputSerializedData, i, z);
    }
}
