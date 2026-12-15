package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class wo3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final rcc c;

    public wo3(boolean[] zArr, rcc rccVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rccVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                rcc rccVar = this.c;
                hp3[] hp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    rccVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                rcc rccVar2 = this.c;
                hp3[] hp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    rccVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
