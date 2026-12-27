package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public wf(int i, d01 d01Var, krd krdVar, LinearLayout linearLayout, long[] jArr, tk7 tk7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = d01Var;
        this.d = krdVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = tk7Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                c68 c68Var = (c68) obj3;
                mgf mgfVar = (mgf) obj2;
                qhe qheVar = (qhe) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((c68) obj5).getValue();
                tL_birthday.month = ((c68) obj4).getValue() + 1;
                if (c68Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = c68Var.getValue();
                }
                ((d01) mgfVar.b).z0.run();
                qheVar.a(tL_birthday);
                return;
            case 1:
                d01 d01Var = (d01) obj5;
                krd krdVar = (krd) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                tk7 tk7Var = (tk7) obj;
                bw0 g = bw0.g(i);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, mfe.h(i).f());
                y66 y66Var = new y66(d01Var.b, krdVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject = (TLObject) obj6;
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        if (yg2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y66Var.f(tLObject, z, new zi2(jArr, j2, tk7Var, (byte) 13));
                }
                y66Var.t = false;
                y66Var.s = (short) 0;
                y66Var.Y(5);
                y66Var.d0(an.M(24.0f), 0.0f);
                y66Var.c0();
                return;
            case 2:
                poe poeVar = (poe) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                fl9 fl9Var = (fl9) obj;
                int currentItem = poeVar.getCurrentItem();
                if (i != currentItem) {
                    fl9 fl9Var2 = (fl9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    poeVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = fl9Var.getX() - ((horizontalScrollView.getWidth() - fl9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(d93.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, fl9Var2, fl9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ua3) obj3, (Context) obj4);
                String M0 = qo6.M0(2131748437, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131748438, null);
                alertDialog$Builder.j(qo6.M0(2131745585, null), new ap((q63) obj5, (z71) obj2, (fgd) obj, this.b, (byte) 3));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                z71 z71Var = (z71) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                d01[] d01VarArr = (d01[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.canceled = Boolean.FALSE;
                    tLMethod.peer = new TLRPC.TL_inputPeerSelf();
                    tLMethod.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vw0(z71Var, d01VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                krd krdVar2 = (krd) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                y66 I = y66.I(((lz7[]) obj5)[0].c, krdVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232369, qo6.M0(2131742309, null), new uud(context, i, wallettransactionArr, (byte) 8), false);
                }
                I.b(2131232860, qo6.M0(2131742307, null), new zg0(context, krdVar2, (byte) 2), false);
                I.d0(0.0f, -an.M(48.0f));
                I.c0();
                return;
        }
    }

    public wf(z71 z71Var, TL_stars.StarsSubscription starsSubscription, int i, d01[] d01VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = z71Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = d01VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public wf(c68 c68Var, c68 c68Var2, c68 c68Var3, int i, mgf mgfVar, qhe qheVar) {
        this.a = (byte) 0;
        this.c = c68Var;
        this.d = c68Var2;
        this.e = c68Var3;
        this.b = i;
        this.f = mgfVar;
        this.h = qheVar;
    }

    public wf(poe poeVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, fl9 fl9Var) {
        this.a = (byte) 2;
        this.c = poeVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = fl9Var;
    }

    public wf(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
