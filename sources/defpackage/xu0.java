package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xu0 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public xu0(int i, TLRPC.TL_error tL_error, nv0 nv0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, m10 m10Var, e eVar, long j) {
        this.d = i;
        this.b = tL_error;
        this.e = nv0Var;
        this.f = tL_inputCheckPasswordSRP;
        this.h = twoStepVerificationActivity;
        this.n = m10Var;
        this.r = eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu0.run():void");
    }

    public xu0(gz5 gz5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.b = gz5Var;
        this.d = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public xu0(TLObject tLObject, int i, ef efVar, Context context, long j, h8c h8cVar, xw0 xw0Var, o oVar) {
        this.b = tLObject;
        this.d = i;
        this.e = efVar;
        this.f = context;
        this.c = j;
        this.h = h8cVar;
        this.n = xw0Var;
        this.r = oVar;
    }

    public xu0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nv0 nv0Var, m10 m10Var, int i) {
        this.e = tL_error;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = nv0Var;
        this.r = m10Var;
        this.d = i;
    }

    public xu0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = user;
        this.r = str3;
        this.c = j;
    }
}
