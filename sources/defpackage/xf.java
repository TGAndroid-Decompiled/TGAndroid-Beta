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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xf(int i, h01 h01Var, z6c z6cVar, LinearLayout linearLayout, long[] jArr, pk7 pk7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = h01Var;
        this.d = z6cVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = pk7Var;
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
                t58 t58Var = (t58) obj3;
                wvd wvdVar = (wvd) obj2;
                cxc cxcVar = (cxc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((t58) obj5).getValue();
                tL_birthday.month = ((t58) obj4).getValue() + 1;
                if (t58Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = t58Var.getValue();
                }
                ((h01) wvdVar.b).z0.run();
                cxcVar.a(tL_birthday);
                return;
            case 1:
                h01 h01Var = (h01) obj5;
                z6c z6cVar = (z6c) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                pk7 pk7Var = (pk7) obj;
                fw0 g = fw0.g(i);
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
                arrayList.add(0, yuc.h(i).f());
                d76 d76Var = new d76(h01Var.b, z6cVar, linearLayout, false, false, true);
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
                        if (fh2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d76Var.f(tLObject, z, new gj2(jArr, j2, pk7Var, (byte) 13));
                }
                d76Var.t = false;
                d76Var.s = (short) 0;
                d76Var.Y(5);
                d76Var.d0(cn.M(24.0f), 0.0f);
                d76Var.c0();
                return;
            case 2:
                y3d y3dVar = (y3d) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                lk9 lk9Var = (lk9) obj;
                int currentItem = y3dVar.getCurrentItem();
                if (i != currentItem) {
                    lk9 lk9Var2 = (lk9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    y3dVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = lk9Var.getX() - ((horizontalScrollView.getWidth() - lk9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(k93.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, lk9Var2, lk9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ab3) obj3, (Context) obj4);
                String M0 = uo6.M0(2131748437, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131748438, null);
                alertDialog$Builder.j(uo6.M0(2131745585, null), new cp((w63) obj5, (d81) obj2, (TLMethod_phone_getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                d81 d81Var = (d81) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                h01[] h01VarArr = (h01[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new zw0(d81Var, h01VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                z6c z6cVar2 = (z6c) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                d76 I = d76.I(((az7[]) obj5)[0].c, z6cVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232369, uo6.M0(2131742309, null), new vcc(context, i, wallettransactionArr, (byte) 6), false);
                }
                I.b(2131232860, uo6.M0(2131742307, null), new ch0(context, z6cVar2, (byte) 2), false);
                I.d0(0.0f, -cn.M(48.0f));
                I.c0();
                return;
        }
    }

    public xf(d81 d81Var, TL_stars.StarsSubscription starsSubscription, int i, h01[] h01VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = d81Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = h01VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public xf(t58 t58Var, t58 t58Var2, t58 t58Var3, int i, wvd wvdVar, cxc cxcVar) {
        this.a = (byte) 0;
        this.c = t58Var;
        this.d = t58Var2;
        this.e = t58Var3;
        this.b = i;
        this.f = wvdVar;
        this.h = cxcVar;
    }

    public xf(y3d y3dVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, lk9 lk9Var) {
        this.a = (byte) 2;
        this.c = y3dVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = lk9Var;
    }

    public xf(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
