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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class we implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public we(int i, jz0 jz0Var, f6c f6cVar, LinearLayout linearLayout, long[] jArr, tj7 tj7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = jz0Var;
        this.d = f6cVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = tj7Var;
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
                s48 s48Var = (s48) obj3;
                sud sudVar = (sud) obj2;
                yvc yvcVar = (yvc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((s48) obj5).getValue();
                tL_birthday.month = ((s48) obj4).getValue() + 1;
                if (s48Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = s48Var.getValue();
                }
                ((jz0) sudVar.b).z0.run();
                yvcVar.a(tL_birthday);
                return;
            case 1:
                jz0 jz0Var = (jz0) obj5;
                f6c f6cVar = (f6c) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                tj7 tj7Var = (tj7) obj;
                hv0 g = hv0.g(i);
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
                arrayList.add(0, ztc.h(i).f());
                y56 y56Var = new y56(jz0Var.b, f6cVar, linearLayout, false, false, true);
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
                        if (dg2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y56Var.f(tLObject, z, new ei2(jArr, j2, tj7Var, (byte) 13));
                }
                y56Var.t = false;
                y56Var.s = (short) 0;
                y56Var.Y(5);
                y56Var.d0(cm.M(24.0f), 0.0f);
                y56Var.c0();
                return;
            case 2:
                z2d z2dVar = (z2d) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                rj9 rj9Var = (rj9) obj;
                int currentItem = z2dVar.getCurrentItem();
                if (i != currentItem) {
                    rj9 rj9Var2 = (rj9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    z2dVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = rj9Var.getX() - ((horizontalScrollView.getWidth() - rj9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(i83.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, rj9Var2, rj9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (y93) obj3, (Context) obj4);
                String M0 = on6.M0(2131748480, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131748481, null);
                alertDialog$Builder.j(on6.M0(2131745627, null), new bo((v53) obj5, (f71) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                f71 f71Var = (f71) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                jz0[] jz0VarArr = (jz0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new bw0(f71Var, jz0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                f6c f6cVar2 = (f6c) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                y56 I = y56.I(((dy7[]) obj5)[0].c, f6cVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232368, on6.M0(2131742382, null), new xac(context, i, wallettransactionArr, (byte) 6), false);
                }
                I.b(2131232859, on6.M0(2131742380, null), new bg0(context, f6cVar2, (byte) 2), false);
                I.d0(0.0f, -cm.M(48.0f));
                I.c0();
                return;
        }
    }

    public we(f71 f71Var, TL_stars.StarsSubscription starsSubscription, int i, jz0[] jz0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = f71Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = jz0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public we(s48 s48Var, s48 s48Var2, s48 s48Var3, int i, sud sudVar, yvc yvcVar) {
        this.a = (byte) 0;
        this.c = s48Var;
        this.d = s48Var2;
        this.e = s48Var3;
        this.b = i;
        this.f = sudVar;
        this.h = yvcVar;
    }

    public we(z2d z2dVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, rj9 rj9Var) {
        this.a = (byte) 2;
        this.c = z2dVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = rj9Var;
    }

    public we(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
