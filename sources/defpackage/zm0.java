package defpackage;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.widget.TextView;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.ui.ExternalActionActivity;
public final class zm0 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public zm0(en0 en0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, p06 p06Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = en0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = p06Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm0.run():void");
    }

    public zm0(int i, Object obj, Serializable serializable, Dialog dialog, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = serializable;
        this.e = dialog;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.r = obj5;
    }

    public zm0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
        this.n = obj6;
        this.r = obj7;
    }

    public zm0(ExternalActionActivity externalActionActivity, ef efVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = efVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = tLMethod_account_getAuthorizationForm;
        this.n = str;
        this.r = str2;
    }

    public zm0(Runnable[] runnableArr, TextView[] textViewArr, int i, z6c z6cVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 6;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = z6cVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
