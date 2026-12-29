package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class z00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;

    public z00(Context context, ule uleVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = uleVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    @Override
    public final void onClick(View view) {
        d15 d15Var;
        ArrayList arrayList;
        TLObject tLObject;
        byte b = this.a;
        TLObject tLObject2 = null;
        Context context = this.c;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        switch (b) {
            case 0:
                e10 e10Var = (e10) obj3;
                ule uleVar = (ule) obj2;
                c45 c45Var = (c45) obj;
                d15 d15Var2 = e10Var.g2;
                if (d15Var2 != null && !d15Var2.f()) {
                    long j2 = this.b;
                    int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    Context context2 = this.c;
                    if ((i == 0 || j2 == t9f.h(e10Var.a).e()) && (arrayList = (d15Var = e10Var.g2).h) != null) {
                        new l10(context2, uleVar, j2, d15Var.d, arrayList, c45Var, false).show();
                    } else {
                        new xea(context2, e10Var.a, e10Var.g2.d, null, j2, c45Var, false, false).show();
                    }
                }
                e10Var.dismiss();
                return;
            case 1:
                l10 l10Var = (l10) obj3;
                t00 t00Var = new t00(context, (ule) obj2, new s00(j, true, null), l10Var.X1);
                t00Var.show();
                t00Var.h2 = (c45) obj;
                l10Var.dismiss();
                return;
            case 2:
                new l10(this.c, (ule) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                return;
            default:
                final xea xeaVar = (xea) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i2 = xeaVar.S1;
                sea seaVar = xeaVar.n2;
                w61 w61Var = xeaVar.i2;
                if (!w61Var.U) {
                    if (xeaVar.X1 != null) {
                        t00 t00Var2 = new t00(context, xeaVar.K0, new s00(j, xeaVar.k2, xeaVar.U0()), xeaVar.X1);
                        t00Var2.show();
                        t00Var2.h2 = runnable;
                        nm.x1(seaVar);
                        xeaVar.dismiss();
                        if (!xeaVar.r2) {
                            nm.i3(new oea(xeaVar, (byte) 5), 500L);
                            return;
                        }
                        return;
                    }
                    w61Var.setLoading(true);
                    int emojiPadding = seaVar.b.getEmojiPadding();
                    bx3 bx3Var = seaVar.b;
                    if (emojiPadding > 0) {
                        bx3Var.m(true);
                    } else if (bx3Var.w) {
                        bx3Var.l();
                    }
                    if (starGift != null) {
                        h7b.v(i2, false).g(xeaVar.W1, xeaVar.k2, xeaVar.l2, xeaVar.T1, xeaVar.U0(), new mea(xeaVar, (byte) 1));
                        return;
                    }
                    p35 p35Var = xeaVar.Y1;
                    final k2d b2 = mk7.w1(i2).b2(Long.valueOf(xeaVar.T1));
                    if (b2 == null) {
                        w61Var.setLoading(false);
                        return;
                    }
                    if (xeaVar.m2 && (tLObject = p35Var.c) != null) {
                        if (tLObject != null) {
                            tLObject2 = tLObject;
                        }
                    } else {
                        tLObject2 = p35Var.b;
                        if (tLObject2 == null && (tLObject2 = p35Var.a) == null) {
                            w61Var.setLoading(false);
                            return;
                        }
                    }
                    if (tLObject2 instanceof umc) {
                        umc umcVar = (umc) tLObject2;
                        if ("XTR".equalsIgnoreCase(umcVar.currency)) {
                            h7b.v(i2, false).e(xeaVar.T1, umcVar, xeaVar.U0(), new nbf() {
                                @Override
                                public final void a(Object obj4, Object obj5) {
                                    byte b3 = r3;
                                    k2d k2dVar = b2;
                                    xea xeaVar2 = xeaVar;
                                    Boolean bool = (Boolean) obj4;
                                    String str = (String) obj5;
                                    switch (b3) {
                                        case 0:
                                            if (bool.booleanValue()) {
                                                Runnable runnable2 = xeaVar2.a2;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                                nm.x1(xeaVar2.n2);
                                                xeaVar2.dismiss();
                                                nm.i3(new b09(k2dVar, (byte) 1), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new v41(xeaVar2.H, xeaVar2.K0).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
                                            }
                                            xeaVar2.i2.setLoading(false);
                                            return;
                                        default:
                                            if (bool.booleanValue()) {
                                                Runnable runnable3 = xeaVar2.a2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                nm.x1(xeaVar2.n2);
                                                xeaVar2.dismiss();
                                                nm.i3(new b09(k2dVar, (byte) 3), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new v41(xeaVar2.H, xeaVar2.K0).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
                                            }
                                            xeaVar2.i2.setLoading(false);
                                            return;
                                    }
                                }
                            });
                            return;
                        } else {
                            mp0.m(new ArrayList(Arrays.asList(b2)), umcVar, null, xeaVar.U0(), new hw0(xeaVar, (byte) 13), new yn9(xeaVar, b2, (byte) 7), new fq9(xeaVar, (byte) 7));
                            return;
                        }
                    } else if (tLObject2 instanceof TLRPC.TL_premiumGiftOption) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject2;
                        if ("XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                            h7b.v(i2, false).e(xeaVar.T1, tL_premiumGiftOption, xeaVar.U0(), new nbf() {
                                @Override
                                public final void a(Object obj4, Object obj5) {
                                    byte b3 = r3;
                                    k2d k2dVar = b2;
                                    xea xeaVar2 = xeaVar;
                                    Boolean bool = (Boolean) obj4;
                                    String str = (String) obj5;
                                    switch (b3) {
                                        case 0:
                                            if (bool.booleanValue()) {
                                                Runnable runnable2 = xeaVar2.a2;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                                nm.x1(xeaVar2.n2);
                                                xeaVar2.dismiss();
                                                nm.i3(new b09(k2dVar, (byte) 1), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new v41(xeaVar2.H, xeaVar2.K0).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
                                            }
                                            xeaVar2.i2.setLoading(false);
                                            return;
                                        default:
                                            if (bool.booleanValue()) {
                                                Runnable runnable3 = xeaVar2.a2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                nm.x1(xeaVar2.n2);
                                                xeaVar2.dismiss();
                                                nm.i3(new b09(k2dVar, (byte) 3), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new v41(xeaVar2.H, xeaVar2.K0).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
                                            }
                                            xeaVar2.i2.setLoading(false);
                                            return;
                                    }
                                }
                            });
                            return;
                        } else if (z21.b()) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                if (parse.getHost().equals("t.me")) {
                                    if (!parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                                        launchActivity.a1 = true;
                                    } else {
                                        launchActivity.b1 = new oea(xeaVar, (byte) 0);
                                    }
                                }
                                f21.u(launchActivity, p35Var.a.bot_url);
                                xeaVar.dismiss();
                                return;
                            }
                            return;
                        } else if (ck0.h().j() && p35Var.g != null) {
                            ?? tLObject3 = new TLObject();
                            tLObject3.user_id = mk7.w1(i2).u1(b2);
                            wy8 a = p35Var.g.a();
                            tLObject3.currency = a.c;
                            tLObject3.amount = (long) (Math.pow(10.0d, ck0.h().g(tLObject3.currency)) * (a.b / 1000000.0d));
                            ck0.h().c(p35Var.a.store_product, new px(xeaVar, (byte) 16));
                            ?? tLMethod = new TLMethod();
                            tLMethod.purpose = tLObject3;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pc8(xeaVar, (Object) tLObject3, (Object) tLMethod, (byte) 11));
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public z00(d01 d01Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = d01Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
