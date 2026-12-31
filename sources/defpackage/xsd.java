package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum xsd implements TLEnum {
    fileGif(-891180321),
    fileJpeg(8322574),
    fileMov(1258941372),
    fileMp3(1384777335),
    fileMp4(-1278304028),
    filePartial(1086091090),
    filePdf(-1373745011),
    filePng(172975040),
    fileUnknown(-1432995067),
    fileWebp(276907596);
    
    private final int constructor;

    xsd(int i) {
        this.constructor = i;
    }

    public static xsd a(InputSerializedData inputSerializedData, int i, boolean z) {
        xsd xsdVar;
        switch (i) {
            case -1432995067:
                xsdVar = fileUnknown;
                break;
            case -1373745011:
                xsdVar = filePdf;
                break;
            case -1278304028:
                xsdVar = fileMp4;
                break;
            case -891180321:
                xsdVar = fileGif;
                break;
            case 8322574:
                xsdVar = fileJpeg;
                break;
            case 172975040:
                xsdVar = filePng;
                break;
            case 276907596:
                xsdVar = fileWebp;
                break;
            case 1086091090:
                xsdVar = filePartial;
                break;
            case 1258941372:
                xsdVar = fileMov;
                break;
            case 1384777335:
                xsdVar = fileMp3;
                break;
            default:
                xsdVar = null;
                break;
        }
        if (xsdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return xsdVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
