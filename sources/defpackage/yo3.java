package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class yo3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final rfc c;

    public yo3(boolean[] zArr, rfc rfcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rfcVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                rfc rfcVar = this.c;
                np3[] np3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    rfcVar.a(null, null, true);
                    return;
                }
                return;
            case 1:
                boolean[] zArr2 = this.b;
                rfc rfcVar2 = this.c;
                np3[] np3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    rfcVar2.a(null, null, true);
                    return;
                }
                return;
            case 2:
                boolean[] zArr3 = this.b;
                rfc rfcVar3 = this.c;
                np3[] np3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    rfcVar3.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr4 = this.b;
                rfc rfcVar4 = this.c;
                np3[] np3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    rfcVar4.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
