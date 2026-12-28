package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class w4d extends u4d {
    @Override
    public final String getName() {
        return "account.webBrowserSettingsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1021538482);
    }
}
