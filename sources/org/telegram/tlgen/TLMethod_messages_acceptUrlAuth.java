package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_messages_acceptUrlAuth extends TLMethod<TLRPC.UrlAuthResult> {
    public int button_id;
    public int flags;
    public String match_code;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public boolean share_phone_number;
    public TL_wallet.inputTonConnectOauthSession tonconnect_session;
    public String url;
    public boolean write_allowed;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(417156754);
        boolean z3 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.write_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.share_phone_number);
        this.flags = flag2;
        if (this.url != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.match_code != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 16, z2);
        this.flags = flag4;
        if (this.tonconnect_session == null) {
            z3 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 32, z3);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
            outputSerializedData.writeInt32(this.button_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.match_code);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.tonconnect_session.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.UrlAuthResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.UrlAuthResult.TLdeserialize(inputSerializedData, i, z);
    }
}
