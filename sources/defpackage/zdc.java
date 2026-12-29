package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class zdc extends mdc {
    public int color;
    public String emoji;
    public double temperature_c;

    @Override
    public final String getName() {
        return "mediaAreaWeather";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.emoji = inputSerializedData.readString(z);
        this.temperature_c = inputSerializedData.readDouble(z);
        this.color = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1235637404);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.emoji);
        outputSerializedData.writeDouble(this.temperature_c);
        outputSerializedData.writeInt32(this.color);
    }
}
