package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ypc extends TLObject {
    public static ypc a(InputSerializedData inputSerializedData, int i, boolean z) {
        kqc kqcVar;
        switch (i) {
            case -1955338397:
                kqcVar = new TLObject();
                break;
            case -1198497870:
                kqcVar = new fqc();
                break;
            case -463335103:
                kqcVar = new kqc();
                break;
            case -320241333:
                kqcVar = new TLObject();
                break;
            case -156895185:
                kqcVar = new TLObject();
                break;
            case -135735141:
                kqcVar = new TLObject();
                break;
            case -125240806:
                kqcVar = new TLObject();
                break;
            case -123988:
                kqcVar = new TLObject();
                break;
            case 558242653:
                kqcVar = new TLObject();
                break;
            case 1103656293:
                ?? tLObject = new TLObject();
                tLObject.chats = new ArrayList<>();
                kqcVar = tLObject;
                break;
            case 1698855810:
                kqcVar = new TLObject();
                break;
            case 1796427406:
                ?? tLObject2 = new TLObject();
                tLObject2.chats = new ArrayList<>();
                kqcVar = tLObject2;
                break;
            default:
                kqcVar = null;
                break;
        }
        return (ypc) TLObject.TLdeserialize("PrivacyRule", kqcVar, inputSerializedData, i, z);
    }
}
