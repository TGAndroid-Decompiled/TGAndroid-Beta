package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ycc implements ip3 {
    public final Integer a;
    public final ab7 b;
    public final int c;
    public final long d;
    public final long e;

    public ycc(Integer num, ab7 ab7Var, int i, long j, long j2) {
        this.a = num;
        this.b = ab7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = adc.U;
            Integer num = this.a;
            hashMap.remove(num);
            adc.T.remove(num);
        }
        ab7 ab7Var = this.b;
        if (str == null) {
            adc.r(ab7Var);
            return;
        }
        TLRPC.Message message = ab7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            adc.u(ab7Var);
            rv7.f(this.c).k(rv7.C1, ab7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        bm.g3(new bf(ab7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        ud1 ud1Var;
        ab7 ab7Var = this.b;
        Integer valueOf = Integer.valueOf(adc.v(ab7Var));
        if (!z) {
            adc.q(valueOf);
        } else if (adc.T.containsKey(valueOf)) {
            adc.V.put(valueOf, ab7Var);
            ud1 ud1Var2 = adc.W;
            if (ud1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    ud1 ud1Var3 = new ud1(S, str, new gxa((byte) 11));
                    adc.W = ud1Var3;
                    ud1Var = ud1Var3;
                } else {
                    return;
                }
            } else {
                ud1Var = ud1Var2;
            }
            ud1Var.i(j, j2, true);
        }
    }
}
