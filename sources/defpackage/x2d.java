package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class x2d extends TLObject {
    private int flags;
    public String privacy_policy_url;
    public ArrayList<bnc> required_types = new ArrayList<>();
    public ArrayList<fnc> values = new ArrayList<>();
    public ArrayList<gnc> errors = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "account.authorizationForm";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.required_types = Vector.deserialize(inputSerializedData, new dpb((byte) 24), z);
        this.values = Vector.deserialize(inputSerializedData, new vsc((byte) 9), z);
        this.errors = Vector.deserialize(inputSerializedData, new vsc((byte) 10), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.privacy_policy_url = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1389486888);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.required_types);
        Vector.serialize(outputSerializedData, this.values);
        Vector.serialize(outputSerializedData, this.errors);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.privacy_policy_url);
        }
    }
}
