package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class yaf {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static zzf b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(waf wafVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(v6f.F(nm.M(14.0f)));
            arrayList.add(v6f.v(fj6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                bxb bxbVar = (bxb) obj;
                int i4 = bxbVar.participants_count;
                if (i4 > 0) {
                    M0 = fj6.H(',', str, i4);
                } else {
                    if (qe2.V(bxbVar)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131748244;
                    }
                    M0 = fj6.M0(i2, null);
                }
                String str2 = bxbVar.title;
                if (wafVar.j == (-bxbVar.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(vaf.i(bxbVar, str2, M0, z));
            }
        }
    }

    public static void b(waf wafVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Activity activity = wafVar.a;
        ule uleVar = wafVar.f;
        sn8 sn8Var = new sn8(activity, (byte) 28);
        sn8Var.setClipChildren(false);
        irc ircVar = wafVar.e.backdrop;
        if (ircVar == null) {
            iArr = cw4.c(0);
        } else {
            iArr = new int[]{ircVar.center_color | (-16777216), ircVar.edge_color | (-16777216), ircVar.pattern_color | (-16777216), ircVar.text_color | (-16777216)};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArr[0], iArr[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(nm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, nm.M(4.0f));
        textView.setBackground(gradientDrawable);
        sn8Var.addView(textView, euh.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(yle.q1(0.5f, yle.u0(yle.s6, uleVar)), PorterDuff.Mode.SRC_IN));
        sn8Var.addView(imageView, euh.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (tLObject == null) {
            cg0Var.setImageDrawable(m(activity, uleVar));
        } else {
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.q(tLObject);
            cg0Var.g(tLObject, sd0Var);
        }
        sn8Var.addView(cg0Var, euh.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        ze zeVar = alertDialog$Builder.a;
        zeVar.P0 = -1.0f;
        zeVar.Z = sn8Var;
        zeVar.V = str;
        zeVar.X = nm.X2(str2);
        alertDialog$Builder.j(fj6.M0(2131746276, null), new hv9(wafVar, runnable, (byte) 29));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        sy3 sy3Var = alertDialog$Builder.o().n;
        if (sy3Var != null && (sy3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) sy3Var.getLayoutParams()).topMargin -= nm.M(2.33f);
            sy3Var.requestLayout();
        }
    }

    public static void c(int i, String str, xv4 xv4Var, am0 am0Var) {
        c F = c.F(i);
        if (!F.R()) {
            u4d u4dVar = F.e;
            if (u4dVar != null) {
                return;
            }
            wcb wcbVar = new wcb((byte) 3, i, F, xv4Var, am0Var, str);
            if (u4dVar != null) {
                wcbVar.run();
                return;
            }
            F.w.add(wcbVar);
            if (F.D == -1) {
                F.o0();
                return;
            }
            return;
        }
        ka5 D = F.D();
        pg pgVar = new pg(D, xv4Var, i, str, r9, am0Var, (byte) 15);
        Runnable[] runnableArr = {pgVar};
        ArrayList arrayList = D.d;
        if (!arrayList.contains(pgVar)) {
            arrayList.add(pgVar);
        }
        runnableArr[0].run();
    }

    public static zzf d(final int i, dz0 dz0Var) {
        zzf zzfVar = b;
        if (zzfVar != null && ((WeakReference) zzfVar.b).get() == dz0Var) {
            return b;
        }
        final zzf zzfVar2 = new zzf(dz0Var);
        b = zzfVar2;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod<>(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final zzf zzfVar3 = zzfVar2;
                switch (b2) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod<>(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final zzf zzfVar3 = zzfVar2;
                switch (b2) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        return zzfVar2;
    }

    public static String e(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return faf.r((k2d) tLObject);
        }
        if (tLObject instanceof bxb) {
            return ((bxb) tLObject).title;
        }
        return fj6.M0(2131750396, null);
    }

    public static TL_wallet.nftItem f(int i, String str) {
        c F = c.F(i);
        if (!TextUtils.isEmpty(str) && F.R()) {
            ArrayList arrayList = F.D().a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                if (str.equalsIgnoreCase(l(i, nftitem))) {
                    return nftitem;
                }
            }
            return null;
        }
        return null;
    }

    public static void g(Activity activity, int i, xv4 xv4Var, String str, dbd dbdVar, ule uleVar) {
        waf wafVar;
        WeakReference weakReference = e;
        if (weakReference == null) {
            wafVar = null;
        } else {
            wafVar = (waf) weakReference.get();
        }
        if (wafVar != null && wafVar.c == xv4Var && wafVar.l) {
            return;
        }
        zzf d2 = d(i, xv4Var);
        waf wafVar2 = new waf(activity, i, xv4Var, str, dbdVar, uleVar);
        wafVar2.a(d2);
        d2.e = new jaf(wafVar2, d2, (byte) 1);
        e = new WeakReference(wafVar2);
        xaf xafVar = new xaf(wafVar2);
        wafVar2.n = new jaf(wafVar2, xafVar, (byte) 2);
        wafVar2.m = new raf(xafVar, (byte) 0);
        wafVar2.l = true;
        xafVar.setOnDismissListener(new jk8(wafVar2, (byte) 15));
        wafVar2.o = new v41(xafVar.c, wafVar2.f);
        xafVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return fj6.M0(2131750392, null);
        }
        if ((tLObject instanceof k2d) && ((k2d) tLObject).id == t9f.h(i).e()) {
            return fj6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, xv4 xv4Var, String str, long j, String str2) {
        if (!xv4Var.L) {
            xv4Var.k1.assigned_to = mk7.w1(i).C1(j);
            xv4Var.k1 = xv4Var.k1;
            xv4Var.l1.run();
            c0 c0Var = new c0(xv4Var, i, (byte) 1);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.username = str;
            tLMethod.collectible = tLObject;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new c95(c0Var, (byte) 2));
        }
        h50.w(str2, k(), 2131623990, 36);
    }

    public static void j(defpackage.v41 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yaf.j(v41, java.lang.String):void");
    }

    public static v41 k() {
        waf wafVar;
        WeakReference weakReference = e;
        dz0 dz0Var = null;
        if (weakReference == null) {
            wafVar = null;
        } else {
            wafVar = (waf) weakReference.get();
        }
        if (wafVar != null && wafVar.l) {
            return wafVar.o;
        }
        WeakReference weakReference2 = c;
        if (weakReference2 != null) {
            dz0Var = (dz0) weakReference2.get();
        }
        if (dz0Var != null && dz0Var.isShowing() && !dz0Var.L) {
            return new v41(dz0Var.c, dz0Var.K0);
        }
        return v41.Y();
    }

    public static String l(int i, TL_wallet.nftItem nftitem) {
        String str;
        if (nftitem != null && nftitem.gift == null && !TextUtils.isEmpty(nftitem.name)) {
            if (ConnectionsManager.getInstance(i).isTestBackend()) {
                str = "UQDZHFndpcOMMeX14z5DRzIZcPtij2Apq13d_jysAJHnip7J";
            } else {
                str = "UQCA14o1-VWhS2efqoh_9M1b_A9DtKTuoqfmkn83AbJzwi4n";
            }
            if (!c.b(nftitem.collection_address, str)) {
                return null;
            }
            Matcher matcher = a.matcher(nftitem.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static wo2 m(Context context, ule uleVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.u0(yle.E7, uleVar), yle.u0(yle.F7, uleVar)});
        gradientDrawable.setShape(1);
        wo2 wo2Var = new wo2(gradientDrawable, context.getResources().getDrawable(2131231194).mutate());
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        wo2Var.e = M;
        wo2Var.f = M2;
        return wo2Var;
    }
}
