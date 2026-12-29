package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zcc extends wcc {
    @Override
    public final String getName() {
        return "joinChatBotResultQueued";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1734105024);
    }
}
