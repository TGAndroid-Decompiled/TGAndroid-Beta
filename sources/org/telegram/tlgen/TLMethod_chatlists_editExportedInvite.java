package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;
public class TLMethod_chatlists_editExportedInvite extends TLMethod<TL_chatlists.TL_exportedChatlistInvite> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;
    public int flags;
    public ArrayList<TLRPC.InputPeer> peers = new ArrayList<>();
    public boolean revoked;
    public String slug;
    public String title;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1698543165);
        int i = this.flags;
        if (this.title != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.revoked);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.chatlist.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.peers);
        }
    }

    @Override
    public TL_chatlists.TL_exportedChatlistInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
