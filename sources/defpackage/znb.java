package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class znb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public znb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        rn2 rn2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((wl3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 1:
                ol.g((CharSequence) this.b);
                ((o2b) this.c).run();
                return;
            case 2:
                boolean[] zArr = (boolean[]) this.c;
                ((ky0) this.b).dismiss();
                if (!zArr[0]) {
                    yg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 3:
                uwb uwbVar = (uwb) this.b;
                Context context = (Context) this.c;
                if (uwbVar.getParentActivity() != null) {
                    rfd rfdVar = new rfd(uwbVar.getParentActivity(), null);
                    ((ky0) rfdVar.a).u0 = false;
                    LinearLayout j3 = cn9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(of6.M0(2131752069, null));
                    ig4.w(textView, wtb.j5, null, 1, 20.0f);
                    j3.addView(textView, sye.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new swb((byte) 0));
                    ((ky0) rfdVar.a).N = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = wtb.F.size();
                    while (i < size) {
                        vtb vtbVar = (vtb) wtb.F.get(i);
                        TLRPC.TL_theme tL_theme = vtbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(vtbVar);
                        }
                        i++;
                    }
                    lub lubVar = new lub(context, uwbVar, arrayList, new ArrayList(), rfdVar);
                    j3.addView(lubVar, sye.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    lubVar.H1(uwbVar.fragmentView.getMeasuredWidth());
                    uwbVar.showDialog((ky0) rfdVar.a);
                    return;
                }
                return;
            case 4:
                ((k6c) this.b).d();
                bw1 bw1Var = ((ct1) this.c).a;
                v3c f0 = v3c.f0(-bw1Var.l6, 0L);
                f0.E = bw1Var;
                bw1Var.presentFragment(f0);
                return;
            case 5:
                y9c y9cVar = (y9c) this.b;
                y9cVar.b2 = false;
                y9cVar.N0();
                ((kfc) this.c).O(true);
                y9cVar.y0();
                return;
            case 6:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((t9c) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(j63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 7:
                at1 at1Var = (at1) this.b;
                ((m8) this.c).d(true);
                dac.a(at1Var.getContext(), at1Var.d);
                return;
            case 8:
                a61 a61Var = (a61) this.b;
                ky0 ky0Var = (ky0) this.c;
                if (a61Var.J > 0) {
                    ol.B3(3.0f, a61Var, null);
                    vx0.APP_ERROR.a();
                    return;
                }
                ky0Var.dismiss();
                return;
            case 9:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new hv9(undoView, (byte) 19), 2);
                return;
            case 10:
                igc igcVar = (igc) this.b;
                File file = (File) this.c;
                Activity X = ol.X(igcVar.getContext());
                if (X != null) {
                    ol.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    igcVar.dismiss();
                    return;
                }
                return;
            case 11:
                shc shcVar = (shc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = shcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    shcVar.d2.remove(l);
                }
                shcVar.T0();
                shcVar.Q1.b(true, hashSet, new mhc(shcVar, (byte) 5), null);
                shcVar.b1(true, true);
                shcVar.U0();
                return;
            case 12:
                final shc shcVar2 = (shc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                by5 I = by5.I(shcVar2.c, shcVar2.H0, (View) view.getParent());
                I.b(2131232602, of6.M0(2131745316, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        shc shcVar3 = shcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = shcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new bw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = shcVar3.n1;
                                    if (eVar3 == null) {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", user2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.b(2131232274, of6.M0(2131747500, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        shc shcVar3 = shcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = shcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new bw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = shcVar3.n1;
                                    if (eVar3 == null) {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", user2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.c0();
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 15:
                pqc pqcVar = (pqc) this.b;
                Activity activity = (Activity) this.c;
                shc shcVar3 = pqcVar.N;
                if (shcVar3 != null) {
                    shcVar3.dismiss();
                    pqcVar.N = null;
                }
                shc shcVar4 = new shc(activity, pqcVar.a, new v73());
                TLRPC.User user2 = pqcVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = pqcVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    shcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                shcVar4.a1(false, true);
                shcVar4.p2 = new mq0((byte) 4);
                pqcVar.N = shcVar4;
                shcVar4.show();
                return;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ii2) this.c).c(z, true);
                return;
            case 17:
                grc grcVar = (grc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        pqc.n((Activity) context2, grcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 18:
                vvc vvcVar = (vvc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    vvcVar.dismiss();
                    r0d r0dVar = new r0d();
                    r0dVar.n0(nftitem);
                    S.presentFragment(r0dVar);
                    return;
                }
                return;
            case 19:
                ((xl1) this.b).run();
                ((lp7[]) this.c)[0].dismiss();
                return;
            case 20:
                ii2 ii2Var = (ii2) this.b;
                TextView textView2 = (TextView) this.c;
                ii2Var.c(!ii2Var.b(), true);
                if (!ii2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 21:
                ((y0d) this.b).i0((Context) this.c);
                return;
            case 22:
                ((ky0) this.b).dismiss();
                ((fvc) this.c).run();
                return;
            case 23:
                ((ky0) this.b).dismiss();
                ((fvc) this.c).run();
                return;
            case 24:
                fvc fvcVar = (fvc) this.c;
                ((ky0) this.b).dismiss();
                if (fvcVar != null) {
                    fvcVar.run();
                    return;
                }
                return;
            default:
                a61 a61Var2 = (a61) this.b;
                int[] iArr = (int[]) this.c;
                if (!a61Var2.R && (rn2Var = a3d.d) != null) {
                    a61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = rn2Var.k();
                        fdd fddVar = new id4(applicationContext, p35.c).i;
                        ybe ybeVar = new ybe(fddVar, (String) rn2Var.e, "/tg-wear-auth/answer", k);
                        fddVar.b.d(0, ybeVar);
                        lnd.a(ybeVar, jj5.f).addOnSuccessListener(new n98(rn2Var, a61Var2, iArr, (byte) 25)).addOnFailureListener(new y2d(a61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        a61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
