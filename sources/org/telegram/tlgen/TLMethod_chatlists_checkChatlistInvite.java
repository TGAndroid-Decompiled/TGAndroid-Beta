package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_chatlists;
public class TLMethod_chatlists_checkChatlistInvite extends TLMethod<TL_chatlists.chatlist_ChatlistInvite> {
    public String slug;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1103171583);
        outputSerializedData.writeString(this.slug);
    }

    @Override
    public TL_chatlists.chatlist_ChatlistInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.chatlist_ChatlistInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
