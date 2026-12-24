package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_setPrivacy extends TLMethod<TL_account.privacyRules> {
    public TLRPC.InputPrivacyKey key;
    public ArrayList<TLRPC.InputPrivacyRule> rules = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-906486552);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }

    @Override
    public TL_account.privacyRules deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.privacyRules.TLdeserialize(inputSerializedData, i, z);
    }
}
