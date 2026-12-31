package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class yyb extends TLObject {
    public int audio_source;
    public String endpoint;
    public int flags;
    public boolean paused;
    public ArrayList<zyb> source_groups = new ArrayList<>();

    public static yyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        yyb yybVar;
        if (1735736008 != i) {
            yybVar = null;
        } else {
            yybVar = new yyb();
        }
        return (yyb) TLObject.TLdeserialize("groupCallParticipantVideo", yybVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "groupCallParticipantVideo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.paused = TLObject.hasFlag(readInt32, 1);
        this.endpoint = inputSerializedData.readString(z);
        this.source_groups = Vector.deserialize(inputSerializedData, new nkb((byte) 12), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.audio_source = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1735736008);
        int flag = TLObject.setFlag(this.flags, 1, this.paused);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.endpoint);
        Vector.serialize(outputSerializedData, this.source_groups);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.audio_source);
        }
    }
}
