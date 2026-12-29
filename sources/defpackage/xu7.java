package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class xu7 extends e implements xq6, ax7, x2g {
    public static final we4 K0 = new we4(null, 0, null);
    public ic9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public an5 F0;
    public final HashMap G0;
    public nm3 H;
    public final int[] H0;
    public float I;
    public ub I0;
    public ValueAnimator J;
    public kn0 J0;
    public int K;
    public sn8 L;
    public w61 M;
    public Boolean N;
    public nu7 O;
    public nva P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public xt7 V;
    public mva W;
    public boolean X;
    public final uu7 Y;
    public final HashMap Z;
    public a75 a;
    public final HashMap a0;
    public final tu7[] b;
    public final pu7[] b0;
    public final ArrayList c;
    public final ue4[] c0;
    public final HashSet d;
    public final xt7 d0;
    public final HashSet e;
    public final ff4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public long i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public boolean n;
    public byte n0;
    public final HashSet o0;
    public final HashSet p0;
    public int q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public HashSet s0;
    public boolean t0;
    public final fw7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public os1 x;
    public final HashSet x0;
    public lu7 y;
    public final zu7[] y0;
    public ic9 z0;

    public xu7() {
        super(null);
        float f;
        this.b = new tu7[]{new tu7(), new tu7(), new tu7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = apa.S0;
        this.U = "";
        boolean z = mk7.g1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new uu7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new pu7[3];
        this.c0 = new ue4[3];
        this.d0 = new xt7(this, (byte) 12);
        this.e0 = new ff4(new bs3((byte) 27), new ld3(ve4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new fw7(this.currentAccount, new yt7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new zu7[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, dc7 dc7Var) {
        return i + "_" + dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(dc7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(tu7 tu7Var, int i) {
        ArrayList arrayList = tu7Var.a;
        HashSet hashSet = tu7Var.b;
        dc7 dc7Var = (dc7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) tu7Var.c.remove(dc7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                dc7 dc7Var2 = (dc7) obj;
                if (dc7Var2 != null && dc7Var2.k != null) {
                    hashSet.remove(dc7.E0(dc7Var2.k) + ":" + dc7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(dc7.E0(dc7Var.k) + ":" + dc7Var.k.id);
        }
        String M1 = M1(dc7Var.k);
        tu7Var.d.remove(M1);
        tu7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(tu7 tu7Var) {
        ArrayList arrayList = tu7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof z2c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(tu7 tu7Var) {
        ArrayList arrayList = tu7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof dc7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof yd4) {
            yd4 yd4Var = (yd4) view;
            if (f < 0.0f) {
                f = yd4Var.getProgress();
            }
            height = nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), yd4Var.k0, yd4Var.l0);
        } else if (view instanceof hd4) {
            hd4 hd4Var = (hd4) view;
            if (f < 0.0f) {
                f = hd4Var.getProgress();
            }
            int i = hd4Var.V.p;
            int i2 = hd4Var.W.p;
            return (1.0f - hd4Var.j0) * nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(c3c c3cVar, c3c c3cVar2) {
        int i;
        int i2;
        if (c3cVar2 != null && (i = c3cVar.date) <= (i2 = c3cVar2.date)) {
            if (i != i2 || c3cVar.id <= c3cVar2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void f2(tu7 tu7Var) {
        ArrayList arrayList = tu7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof dc7) && (i2 = i2 + 1) > 300) {
                N1(tu7Var, i);
                i--;
            }
            i++;
        }
    }

    public static ule i0(xu7 xu7Var) {
        return xu7Var.resourceProvider;
    }

    public static ule j0(xu7 xu7Var) {
        return xu7Var.resourceProvider;
    }

    public static void p0(le4 le4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = le4Var.i;
        String l = fw7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = fw7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList q = x3f.q(l2);
        int size = q.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = q.get(i3);
            i3++;
            String i4 = fw7.i(((p3f) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language)) {
            lowerCase = "en";
        } else {
            lowerCase = language.toLowerCase();
        }
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String I0 = h2f.I0(str3);
            if (I0 == null) {
                I0 = str3;
            }
            arrayList.add(new je4(I0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                le4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131747797, null).concat(" ￼"));
        to2 to2Var = new to2(2131232464, 2);
        to2Var.c(nm.M(12.0f));
        spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new je4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        float f;
        yv6 yv6Var;
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        ViewPropertyAnimator animate = viewGroup.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(i63.h);
        if (z) {
            yv6Var = null;
        } else {
            yv6Var = new yv6(viewGroup, (byte) 26);
        }
        interpolator.withEndAction(yv6Var).start();
    }

    public static void w0(tu7 tu7Var, List list, we4 we4Var) {
        HashMap hashMap = tu7Var.d;
        if (we4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), we4Var);
                }
            }
        }
    }

    public final pu7 A0(int i) {
        int U;
        su7 su7Var = this.b[i].h;
        if (su7Var != null && su7Var.getChildCount() != 0 && su7Var.canScrollVertically(-1)) {
            float height = (su7Var.getHeight() - su7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < su7Var.getChildCount(); i2++) {
                View childAt = su7Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = U;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void A1(int i) {
        if (!this.h) {
            if (i != 0) {
                if (i == 1) {
                    tu7[] tu7VarArr = this.b;
                    tu7 tu7Var = tu7VarArr[1];
                    if (!tu7Var.E) {
                        tu7Var.G = true;
                        return;
                    }
                    tu7Var.G = false;
                    if (X0(tu7Var) && !tu7Var.t && !tu7Var.F) {
                        tu7 tu7Var2 = tu7VarArr[1];
                        tu7Var2.F = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = 30;
                        tLMethod.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new se7(this, tu7Var2, (byte) 3)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            G1();
        }
    }

    public final void B0(int i, dc7 dc7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fw7 fw7Var = this.u0;
        if (i == 0 && dc7Var != null && fw7Var.k(dc7Var.k) == 2 && (j = fw7Var.j(dc7Var.k)) != null && !"?".equals(j)) {
            x3f x3fVar = getMessagesController().o4;
            String l = fw7.l(this.currentAccount);
            x3fVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (dc7Var == null) {
                str = null;
            } else {
                str = dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
            }
            zt6.x(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (dc7Var != null && dc7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (dc7Var != null) {
                str2 = dc7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (dc7Var == null) {
                i2 = 0;
            } else {
                i2 = dc7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (dc7Var != null && dc7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = dc7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long E0 = dc7.E0(dc7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (x3fVar.w) {
                    x3fVar.w.put(E0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + x3fVar.getUserConfig().p() + " chatTr=" + x3fVar.v() + " avail=" + x3fVar.z(E0) + " hasSetting=" + x3fVar.a.indexOfKey(E0) + " hidden=" + x3fVar.D(E0) + " restricted=" + x3fVar.A(j) + " chatTo=" + x3fVar.o(E0));
                mk7 messagesController = x3fVar.getMessagesController();
                if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && x3fVar.v() && !x3fVar.D(E0) && !x3fVar.A(j)) {
                    boolean F = x3fVar.F(E0);
                    x3fVar.x.add(Long.valueOf(E0));
                    if (x3fVar.a.indexOfKey(E0) >= 0) {
                        if (!F && x3fVar.F(E0)) {
                            ex7.f(x3fVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    synchronized (x3fVar) {
                        x3fVar.b.add(Long.valueOf(E0));
                        x3fVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(x3fVar.o(E0))) {
                            x3fVar.d.put(Long.valueOf(E0), l);
                        }
                        x3fVar.a.put(E0, Boolean.TRUE);
                    }
                    x3fVar.P();
                    ArrayList arrayList = (ArrayList) x3fVar.n.X.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            dc7 dc7Var2 = (dc7) obj2;
                            if (dc7Var2 != null && x3fVar.b(dc7Var2.k) && dc7Var2.w6(false)) {
                                ex7.f(x3fVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    ex7.f(x3fVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        tu7 tu7Var = this.b[0];
        while (true) {
            su7 su7Var = tu7Var.h;
            if (su7Var != null && i < su7Var.getChildCount()) {
                View childAt = tu7Var.h.getChildAt(i);
                if (childAt instanceof yd4) {
                    yd4 yd4Var = (yd4) childAt;
                    if (yd4Var.getMessage() != null) {
                        tu7Var.g.add(M1(yd4Var.getMessage().k));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void C0() {
        tu7[] tu7VarArr;
        int i = this.w;
        int i2 = apa.S0;
        if (i != i2) {
            this.w = i2;
            for (tu7 tu7Var : this.b) {
                su7 su7Var = tu7Var.h;
                if (su7Var != null) {
                    su7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < tu7Var.h.getChildCount(); i3++) {
                        View childAt = tu7Var.h.getChildAt(i3);
                        if (childAt instanceof yd4) {
                            yd4 yd4Var = (yd4) childAt;
                            if (yd4Var.J0 != apa.S0) {
                                dc7 dc7Var = yd4Var.U;
                                if (dc7Var != null) {
                                    yd4Var.x(dc7Var, yd4Var.V);
                                } else {
                                    yd4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void C1() {
        if (!this.h) {
            D1();
            uu7 uu7Var = this.Y;
            if (!uu7Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    uu7 uu7Var2 = (uu7) it.next();
                    if (uu7Var2.b()) {
                        z = true;
                    } else if (uu7Var2.b == uu7Var.b) {
                        it.remove();
                    }
                }
                for (uu7 uu7Var3 : this.a0.values()) {
                    z |= uu7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    tu7[] tu7VarArr = this.b;
                    for (tu7 tu7Var : tu7VarArr) {
                        su7 su7Var = tu7Var.h;
                        if (nu8.B(su7Var)) {
                            int i = su7.G3;
                            su7Var.U1();
                        }
                    }
                    for (int i2 = 0; i2 < tu7VarArr.length; i2++) {
                        J1(i2);
                        H1(i2);
                    }
                }
            }
        }
    }

    public final void D0(int i) {
        tu7 tu7Var = this.b[i];
        tu7Var.a.clear();
        tu7Var.b.clear();
        tu7Var.c.clear();
        tu7Var.d.clear();
        tu7Var.e.clear();
        tu7Var.g.clear();
        tu7Var.q = null;
        tu7Var.s = Utilities.b.nextInt(3);
        tu7Var.I = null;
        tu7Var.v = false;
        tu7Var.L.clear();
        zu7 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            tu7[] tu7VarArr = this.b;
            if (i < tu7VarArr.length) {
                su7 su7Var = tu7VarArr[i].h;
                if (su7Var != null) {
                    for (int i2 = 0; i2 < su7Var.getChildCount(); i2++) {
                        View childAt = su7Var.getChildAt(i2);
                        if (childAt instanceof yd4) {
                            ((yd4) childAt).B();
                        } else if (childAt instanceof hd4) {
                            ((hd4) childAt).p();
                        }
                    }
                    u0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void E0() {
        nm3 nm3Var = this.H;
        if (nm3Var != null && this.Q) {
            nm3Var.post(new yv6(nm3Var, (byte) 28));
            this.H.r.getText().clear();
            nm.x1(this.H.r);
            this.H.r.clearFocus();
            this.H.setCloseButtonVisible(false);
            Y1(false);
        }
    }

    public final void E1(int i) {
        boolean z;
        if (i != 0 && i != 1) {
            return;
        }
        tu7 tu7Var = this.b[i];
        if (tu7Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            tu7Var.A = z;
            tu7Var.C = true;
            tu7Var.H = false;
            j2(i, true);
            y1(i, true);
            return;
        }
        tu7Var.f.clear();
        j2(i, true);
        S1(i);
    }

    @Override
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (nm.g(str)) {
            v41.b0(this).i(fj6.M0(2131743609, null)).j();
        }
    }

    public final void F1(yu7 yu7Var) {
        zu7 zu7Var;
        if (!TextUtils.isEmpty(yu7Var.f) && getParentActivity() != null) {
            zu7[] zu7VarArr = this.y0;
            int length = zu7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    zu7Var = zu7VarArr[i];
                    if (zu7Var != null && (zu7Var.d.contains(yu7Var) || zu7Var.c.contains(yu7Var))) {
                        break;
                    }
                    i++;
                } else {
                    zu7Var = null;
                    break;
                }
            }
            if (zu7Var != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = yu7Var.b.random_id;
                tLMethod.media = false;
                ConnectionsManager.getInstance(zu7Var.a).sendRequest(tLMethod, null);
            }
            f21.t(getParentActivity(), Uri.parse(yu7Var.f), true, false, false, null, null, false, getMessagesController().r4.S2.f, false, false);
        }
    }

    public final FrameLayout G0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(nm.M(24.0f), nm.M(24.0f), nm.M(24.0f), nm.M(24.0f));
        frameLayout.addView(linearLayout, euh.e(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        linearLayout.addView(cg0Var, euh.r(130, 130, 1));
        zz6.e0(this.currentAccount).g2(cg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747845;
        } else if (i == 2) {
            i2 = 2131747846;
        } else {
            i2 = 2131747847;
        }
        textView.setText(fj6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = y69.l(linearLayout, textView, euh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747848;
        } else if (i == 2) {
            i3 = 2131747849;
        } else {
            i3 = 2131747850;
        }
        l.setText(fj6.M0(i3, null));
        l.setTextSize(14.0f);
        ane.X(l, yle.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        tu7 tu7Var = this.b[0];
        if (tu7Var.E && !tu7Var.y && X0(tu7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    tu7Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                tu7Var.u = false;
                tu7Var.w = false;
                tu7Var.H = false;
                tu7Var.A = true;
                tu7Var.B = tu7Var.t;
                this.b0[0] = null;
                su7 su7Var = tu7Var.h;
                if (su7Var != null) {
                    su7Var.I0();
                    tu7Var.h.j3.O(false);
                    tu7Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                z0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final ni2 H0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624332, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131745329, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(fj6.M0(2131745336, null));
        textView2.setTextSize(14.0f);
        ane.X(textView2, yle.s6, getResourceProvider());
        textView2.setGravity(17);
        ni2 ni2Var = new ni2(context, textView, textView2, imageView);
        ni2Var.setOrientation(1);
        ni2Var.setGravity(17);
        ni2Var.setPadding(nm.M(24.0f), nm.M(12.0f), nm.M(24.0f), nm.M(12.0f));
        ni2Var.addView((View) imageView, euh.t(130, 130, 1, 0, 0, 0, 16));
        ni2Var.addView(textView, euh.o(-1, -2));
        ni2Var.addView(textView2, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ni2Var;
    }

    public final void H1(int i) {
        su7 su7Var;
        int height;
        Iterator it;
        float size;
        yu7 yu7Var;
        int i2;
        yu7 yu7Var2;
        int indexOf;
        int i3;
        zu7 zu7Var;
        int i4;
        View view;
        Integer num;
        float f;
        zu7 o0 = o0(i);
        tu7 tu7Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (!this.h) {
                su7 su7Var2 = tu7Var.h;
                HashMap hashMap = tu7Var.L;
                if (su7Var2 != null && tu7Var.u) {
                    if ((!tu7Var.t || !tu7Var.y) && !tu7Var.w && !c1() && (height = (su7Var = tu7Var.h).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < su7Var.getChildCount(); i5++) {
                            View childAt = su7Var.getChildAt(i5);
                            if (childAt instanceof yd4) {
                                yd4 yd4Var = (yd4) childAt;
                                if (yd4Var.getMessage() != null) {
                                    String M1 = M1(yd4Var.getMessage().k);
                                    hashMap2.put(M1, childAt);
                                    hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = tu7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof dc7) {
                                arrayList3.add(M1(((dc7) obj).k));
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            int i7 = 1;
                            int i8 = -1;
                            for (int size3 = arrayList3.size() - 1; size3 >= 0 && i8 < 0; size3--) {
                                if (hashMap2.containsKey(arrayList3.get(size3))) {
                                    i8 = size3;
                                }
                            }
                            float f2 = 0.0f;
                            while (hashMap.values().iterator().hasNext()) {
                                f2 += ((Integer) it.next()).intValue();
                            }
                            if (hashMap.isEmpty()) {
                                size = height / 4.0f;
                            } else {
                                size = f2 / hashMap.size();
                            }
                            int i9 = 0;
                            while (true) {
                                yu7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    yu7Var2 = null;
                                } else {
                                    yu7Var2 = (yu7) h50.g(i7, arrayList);
                                }
                                if (yu7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(yu7Var2.i);
                                }
                                if (yu7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = o0.f;
                                } else {
                                    i2 = i7;
                                    i3 = o0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (yu7Var2 != null && tu7Var.v) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    zu7Var = o0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && yu7Var2 != null) {
                                        break;
                                    }
                                    if (view2 != null) {
                                        view = view2;
                                        num = Integer.valueOf(view2.getHeight());
                                    } else {
                                        view = view2;
                                        num = (Integer) hashMap.get(arrayList3.get(i11));
                                    }
                                    if (num != null) {
                                        f = num.intValue();
                                    } else {
                                        f = size;
                                    }
                                    f3 += f;
                                    if (i11 >= i10 && (yu7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    o0 = zu7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && yu7Var2 == null && tu7Var.v) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                yu7 yu7Var3 = (yu7) arrayList2.remove(0);
                                yu7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(yu7Var3);
                                i7 = i2;
                                i9 = i7;
                                o0 = zu7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                g2(tu7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                yu7Var = (yu7) h50.g(i2, arrayList);
                            }
                            yu7 yu7Var4 = yu7Var;
                            if (arrayList2.isEmpty()) {
                                if (yu7Var4 == null || (arrayList3.indexOf(yu7Var4.i) <= i8 && !tu7Var.v)) {
                                    P1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final su7 I0(Context context, int i) {
        tu7 tu7Var = this.b[i];
        su7 su7Var = new su7(this, context, i, new e(this, i, tu7Var, context, (byte) 7), new tg(this, i, tu7Var, (byte) 10), new oi(this, i, (byte) 17));
        su7Var.setClipToPadding(false);
        su7Var.setPadding(0, R0(), 0, S0(i));
        su7Var.l(new ou7(this, i, su7Var, tu7Var));
        this.glassEngine.b(su7Var);
        return su7Var;
    }

    public final void J0(Context context, int i) {
        tu7 tu7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        vu7 vu7Var = new vu7(context);
        kn0 kn0Var = this.J0;
        if (kn0Var == null) {
            a75 a75Var = new a75();
            this.a = a75Var;
            a75Var.a(getThemedColor(yle.X5));
            kn0 kn0Var2 = new kn0(a75Var, a75Var, a75Var);
            this.J0 = kn0Var2;
            kn0Var = kn0Var2;
        }
        in0 c = kn0Var.c(vu7Var, new bn0(yle.X5, this.resourceProvider), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        vu7Var.setBackground(c);
        vu7Var.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
        u0i.b(vu7Var, 0.02f, 1.2f);
        int i2 = yle.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = nm.M(19.0f);
        int themedColor2 = getThemedColor(yle.xi);
        int q1 = yle.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(yle.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232461);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, euh.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(fj6.M0(2131747832, null));
        linearLayout.addView(textView, euh.t(-2, -2, 16, 5, 0, 0, 0));
        vu7Var.addView(linearLayout, euh.e(-2, -1, 17));
        vu7Var.setOnClickListener(new v0(this, i, (byte) 14));
        vu7Var.setVisibility(4);
        vu7Var.setAlpha(0.0f);
        frameLayout.addView(vu7Var, euh.e(-2, -1, 17));
        tu7Var.k = frameLayout;
        tu7Var.l = vu7Var;
        tu7Var.m = linearLayout;
        tu7Var.n = imageView;
        tu7Var.o = textView;
        tu7Var.p = Boolean.FALSE;
    }

    public final void J1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.J1(int):void");
    }

    public final void K0(String str) {
        int i;
        HashSet g = rv7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            rv7.o(this.currentAccount, g);
            rv7.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        String H0 = h2f.H0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        v41.b0(this).K(2131624122, h2f.A0(nm.X2(fj6.a0(null, null, i, H0))), fj6.M0(2131745018, null), new xt7(this, (byte) 13)).j();
    }

    public final void K1(yv1 yv1Var, int i, dc7 dc7Var) {
        ye4 M0 = M0(i, dc7Var, "open_post", null);
        we4 we4Var = M0.f;
        if (we4Var != null) {
            yv1Var.Rb = new j01(we4Var, new int[]{M0.d}, dc7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        yv1Var.Sb = M0;
    }

    @Override
    public final void L() {
        C0();
        os1 os1Var = this.x;
        if (os1Var != null) {
            A1(os1Var.getCurrentPosition());
        }
    }

    public final String L0(int i, dc7 dc7Var) {
        String j;
        if (i == 0 && dc7Var != null && fw7.f(this.currentAccount)) {
            TLRPC.Message message = dc7Var.k;
            fw7 fw7Var = this.u0;
            if (fw7Var.k(message) != 0 && (j = fw7Var.j(dc7Var.k)) != null && !"?".equals(j) && h2f.H0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final a8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        a8 a8Var = new a8(0, this.resourceProvider, getParentActivity(), z, z2);
        a8Var.k(str, i, null);
        a8Var.setMinimumWidth(160);
        a8Var.setOnClickListener(new wy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        return a8Var;
    }

    public final ye4 M0(int i, dc7 dc7Var, String str, String str2) {
        long j;
        int j1;
        String str3;
        bxb O0 = getMessagesController().O0(Long.valueOf(-dc7.E0(dc7Var.k)));
        long E0 = dc7.E0(dc7Var.k);
        if (O0 != null && !O0.min) {
            j = O0.access_hash;
        } else {
            j = 0;
        }
        tu7[] tu7VarArr = this.b;
        Integer num = (Integer) tu7VarArr[i].e.get(M1(dc7Var.k));
        if (num != null) {
            j1 = num.intValue();
        } else {
            j1 = dc7Var.j1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new ye4(E0, j, j1, str, str2, str3, (we4) tu7VarArr[i].d.get(M1(dc7Var.k)), ve4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(nm.M(220.0f));
        linearLayout.setMinimumHeight(nm.M(64.0f));
        int themedColor = getThemedColor(yle.z8);
        int themedColor2 = getThemedColor(yle.y8);
        int themedColor3 = getThemedColor(yle.C5);
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            if (z) {
                i2 = 2131232337;
            } else {
                i2 = 2131232336;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, euh.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747837;
            } else {
                i3 = 2131747830;
            }
            textView.setText(fj6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, euh.t(-2, -2, 1, 0, 3, 0, 0));
            float M = nm.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new fy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, euh.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void O0() {
        boolean z;
        if (mk7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        mk7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.D0 = z;
        tu7[] tu7VarArr = this.b;
        g2(tu7VarArr[0]);
        g2(tu7VarArr[1]);
    }

    public final void O1(ye4 ye4Var) {
        this.e0.b();
        String i = ve4.i(this.currentAccount);
        if (i != null) {
            ve4.e.postRunnable(new pe4(i, ye4Var, (byte) 0));
        }
    }

    public final int P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.P0():int");
    }

    public final void P1(int i) {
        zu7 o0 = o0(i);
        if (o0 != null && !this.h) {
            int i2 = this.classGuid;
            wt7 wt7Var = new wt7(this, i, (byte) 1);
            if (!o0.g && !o0.h && o0.c.isEmpty()) {
                o0.g = true;
                ?? tLMethod = new TLMethod();
                tLMethod.for_you = o0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod, new lc((byte) 0), new fh7(o0, wt7Var, (byte) 4));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void Q0(int i, dc7 dc7Var, ArrayList arrayList) {
        String sb;
        bxb O0 = getMessagesController().O0(Long.valueOf(-dc7.E0(dc7Var.k)));
        if (TextUtils.isEmpty(qe2.K(O0, false))) {
            sb = null;
        } else {
            String K = qe2.K(getMessagesController().O0(Long.valueOf(-dc7.E0(dc7Var.k))), false);
            String k = h50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = nu8.p(k, K, "/");
                p.append(dc7Var.j1());
                sb = p.toString();
            } else {
                StringBuilder l = h50.l(k, "c/");
                l.append(-dc7.E0(dc7Var.k));
                l.append("/");
                l.append(dc7Var.j1());
                sb = l.toString();
            }
        }
        noa noaVar = new noa(getParentActivity(), arrayList, null, qe2.V(O0), sb, false, this.resourceProvider);
        noaVar.m2 = new wq(this, i, dc7Var, (byte) 11);
        showDialog(noaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        tu7 tu7Var = this.b[i];
        cn7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = tu7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof dc7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                dc7 dc7Var = (dc7) obj;
                ArrayList arrayList3 = (ArrayList) tu7Var.c.get(dc7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        dc7 dc7Var2 = (dc7) obj2;
                        if (dc7Var2 != null && (message = dc7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = dc7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        c3c c3cVar = tu7Var.I;
        c3c c3cVar2 = tu7Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new xe7(messagesStorage, i, new ArrayList(arrayList), c3cVar, c3cVar2, (byte) 23));
    }

    public final int R0() {
        int i;
        gva gvaVar = this.simpleActionBar;
        if (gvaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (gvaVar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        su7 su7Var = this.b[0].h;
        String str = null;
        if (su7Var != null && su7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < su7Var.getChildCount()) {
                View childAt = su7Var.getChildAt(i);
                if (childAt instanceof yd4) {
                    yd4 yd4Var = (yd4) childAt;
                    if (yd4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > su7Var.getPaddingTop()) {
                        str2 = M1(yd4Var.getMessage().k);
                        i3 = childAt.getTop() - su7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        mk7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int i2;
        int i3 = this.K;
        if (P0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = nm.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.S);
        }
        return M;
    }

    public final void S1(int i) {
        tu7 tu7Var;
        su7 su7Var;
        if (i >= 0) {
            tu7[] tu7VarArr = this.b;
            if (i < tu7VarArr.length && (su7Var = (tu7Var = tu7VarArr[i]).h) != null) {
                if (su7Var.i3.K0() < 2) {
                    tu7Var.h.E0(0);
                    return;
                }
                this.b0[i] = null;
                t37 t37Var = tu7Var.i;
                if (t37Var == null) {
                    su7 su7Var2 = tu7Var.h;
                    t37Var = new t37(su7Var2, su7Var2.i3);
                    tu7Var.i = t37Var;
                    t37Var.h = new ut7(this);
                    t37Var.i = new yz3(this, (byte) 2);
                }
                t37Var.e(1);
                tu7Var.i.d(0, 0, false, false);
            }
        }
    }

    public final float T0(int i) {
        float U1 = U1(i);
        int R0 = R0() - nm.M(9.0f);
        return Math.max(R0(), ((nm.M(48.0f) + R0) - nm.M(4.0f)) - U1);
    }

    public final void T1(String str) {
        boolean z;
        if (!str.equals(this.U)) {
            this.U = str;
            tu7[] tu7VarArr = this.b;
            tu7 tu7Var = tu7VarArr[2];
            xt7 xt7Var = this.V;
            if (xt7Var != null) {
                nm.r(xt7Var);
            }
            this.V = null;
            tu7Var.a.clear();
            tu7Var.b.clear();
            tu7Var.c.clear();
            tu7Var.d.clear();
            z0(2);
            tu7Var.e.clear();
            tu7Var.q = null;
            tu7Var.u = false;
            tu7Var.w = false;
            tu7Var.v = false;
            tu7Var.x = false;
            g2(tu7Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                su7 su7Var = tu7VarArr[2].h;
                r0(this.x, !z);
                r0(su7Var, z);
                if (z) {
                    su7Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new au7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            xt7 xt7Var2 = new xt7(this, (byte) 1);
            this.V = xt7Var2;
            nm.i3(xt7Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null && gvaVar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - nm.M(48.0f)) / 2) + i;
    }

    public final float U1(int i) {
        su7 su7Var;
        View m;
        int M = nm.M(48.0f);
        if (i < 0 || i >= 2 || (su7Var = this.b[i].h) == null || su7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (su7Var.i3.K0() > 0 || (m = su7Var.i3.m(0)) == null || (su7Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, su7Var.getPaddingTop() - m.getY()));
    }

    public final void V0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void V1(int i, dc7 dc7Var, boolean z) {
        if (z) {
            O1(M0(i, dc7Var, "feed.likePost", null));
            eu2.v(null, 2131747836, v41.b0(this), 2131624127, 36);
            return;
        }
        fk7 fk7Var = new fk7(new WeakReference(this), new int[]{2}, (byte) 25);
        this.e0.b();
        int i2 = this.currentAccount;
        ye4 M0 = M0(i, dc7Var, "feed.dislikePost", null);
        String i3 = ve4.i(i2);
        if (i3 != null) {
            ve4.e.postRunnable(new ex2(M0, fk7Var, i3, (byte) 24));
        }
        rv7.m(this.currentAccount, -dc7.E0(dc7Var.k), new ca5(this, fk7Var, (byte) 14), true);
        tu7 tu7Var = this.b[i];
        if (tu7Var.a.remove(dc7Var)) {
            tu7Var.c.remove(dc7Var);
            g2(tu7Var);
        }
        eu2.v(null, 2131747829, v41.b0(this), 2131624126, 36);
    }

    public final void W1(boolean z, boolean z2) {
        tu7[] tu7VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            mk7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                tu7VarArr = this.b;
                if (i >= tu7VarArr.length) {
                    break;
                }
                pu7[] pu7VarArr = this.b0;
                if (!z2) {
                    pu7VarArr[i] = A0(i);
                } else {
                    pu7 pu7Var = pu7VarArr[i];
                    if (pu7Var != null) {
                        pu7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (uu7 uu7Var : this.Z.values()) {
                uu7Var.a(f);
            }
            this.Y.a(f);
            if (!mk7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(tu7VarArr[i2]);
                }
            }
        }
    }

    @Override
    public final void X() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof yq6) {
                    ((yq6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final nn0 Y0(boolean z) {
        float f;
        float f2;
        nn0 nn0Var = new nn0(this.resourceProvider);
        nn0Var.e = new dn7((byte) 5);
        nn0Var.f(285212672, 117440511);
        nn0Var.e(536870912, 301989887);
        nn0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = nm.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = nm.O(f2);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = nm.O(0.4f);
        float O4 = nm.O(0.4f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        return nn0Var;
    }

    public final void Y1(boolean z) {
        float f;
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.I;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new au7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(i63.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    @Override
    public final View Z() {
        return this.fragmentView;
    }

    public final void Z1(hd4 hd4Var) {
        int i;
        boolean z;
        final yu7 ad = hd4Var.getAd();
        if (ad != null) {
            trc trcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final h16 L = h16.L(this, hd4Var);
                h16 M = L.M();
                a8 a8Var = null;
                M.b(2131232072, fj6.M0(2131753710, null), new hp1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = f21.x(parse, null, null, f21.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232219, str2, new Runnable(this) {
                        public final xu7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            yu7 yu7Var = ad;
                            h16 h16Var = L;
                            xu7 xu7Var = this.b;
                            switch (b) {
                                case 0:
                                    h16Var.v();
                                    xu7Var.F1(yu7Var);
                                    return;
                                default:
                                    xu7Var.s1(h16Var, yu7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        mn textView = a8Var2.getTextView();
                        textView.setMaxWidth(nm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232103, str3, new gu7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232200, str4, new gu7(this, ad, (byte) 1), false);
                }
                L.b(2131232103, fj6.M0(2131744668, null), new d30(L, M, (byte) 6), false);
                L.k();
                L.b(2131232118, fj6.M0(2131751690, null), new gu7(this, ad, (byte) 2), false);
                L.b(2131232200, fj6.M0(2131754939, null), new xt7(this, (byte) 5), false);
                if (trcVar.can_report) {
                    L.b(2131232083, fj6.M0(2131745759, null), new Runnable(this) {
                        public final xu7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            yu7 yu7Var = ad;
                            h16 h16Var = L;
                            xu7 xu7Var = this.b;
                            switch (b) {
                                case 0:
                                    h16Var.v();
                                    xu7Var.F1(yu7Var);
                                    return;
                                default:
                                    xu7Var.s1(h16Var, yu7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i2);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (a8Var != null) {
                        if (a8Var == a8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a8Var.n(12, true, z);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.n(12, false, true);
                    }
                }
                int M2 = nm.M(48.0f);
                if (trcVar.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = nm.M(16.0f) + nm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M4 = nm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int width = hd4Var.getWidth();
                float f = width;
                float z2 = zt6.z((((this.fragmentView.getRootView().getHeight() - R0) - M4) - M3) - nm.M(16.0f), hd4Var.getHeight(), (width - nm.M(16.0f)) / f, 0.3f);
                float M5 = nm.M(22.0f) / z2;
                V0();
                L.Z(new qu7(M5, z2, getThemedColor(yle.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = z2;
                L.a0 = true;
                L.W = R0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - z2) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        ub ubVar = this.I0;
        if (ubVar != null && ubVar.getVisibility() == 0) {
            this.I0.setVisibility(8);
            this.I0.setBackground(null);
            X1(true);
        }
    }

    public final void a2() {
        gva gvaVar;
        View backButton;
        int i;
        su7 su7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (gvaVar = this.simpleActionBar) != null && (backButton = gvaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            an5 an5Var = this.F0;
            if (an5Var != null) {
                an5Var.f(true);
            }
            an5 an5Var2 = new an5(getParentActivity(), 1);
            an5Var2.r(true);
            an5Var2.d = 3500L;
            an5Var2.a0 = true;
            an5Var2.e = true;
            an5Var2.s(12.0f);
            an5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            an5Var2.x(14.0f);
            an5Var2.j1 = nm.O(16.0f);
            an5Var2.H = nm.O(7.0f);
            an5Var2.I = nm.O(6.0f);
            an5Var2.k1 = nm.O(2.5f);
            an5Var2.l1 = nm.O(4.0f);
            this.F0 = an5Var2;
            an5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, nm.M(8.0f), 0);
            os1 os1Var = this.x;
            if (os1Var != null) {
                i = os1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            tu7 tu7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (su7Var = tu7Var.h) != null) {
                an5Var2.Y0 = su7Var;
                an5Var2.invalidate();
            } else {
                an5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131747814, null));
            spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) fj6.M0(2131747813, null));
            an5Var2.v(spannableStringBuilder);
            an5Var2.u0 = new fk7(this, an5Var2, (byte) 23);
            ((FrameLayout) this.fragmentView).addView(an5Var2, euh.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            an5Var2.q(0.0f, scaleX - an5Var2.getPaddingLeft());
            an5Var2.setTranslationY((height - nm.O(1.67f)) + nm.M(4.0f));
            an5Var2.y();
        }
    }

    public final boolean b1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            tu7 tu7Var = this.b[i];
            if ((i == 2 || tu7Var.E) && tu7Var.a.isEmpty()) {
                if (i == 2 || !tu7Var.y) {
                    if (tu7Var.t || !tu7Var.u) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (!mk7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && rv7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (mk7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || rv7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final boolean c1() {
        if (!this.Y.b()) {
            for (uu7 uu7Var : this.Z.values()) {
                if (uu7Var.b()) {
                    return true;
                }
            }
            for (uu7 uu7Var2 : this.a0.values()) {
                if (uu7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof dc7) {
                long E0 = dc7.E0(((dc7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && rv7.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 11));
        mva E = this.simpleActionBar.E();
        this.W = E;
        if (this.X) {
            i = 2131232465;
        } else {
            i = 2131232467;
        }
        this.P = E.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232466);
        this.simpleActionBar.setBackButtonContentDescription(fj6.M0(2131747824, null));
        FrameLayout tx5Var = new tx5((byte) 8, context, this);
        ut7 ut7Var = new ut7(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(tx5Var, ut7Var);
        int i2 = yle.X5;
        ane.h(i2, getResourceProvider(), tx5Var);
        this.fragmentView = tx5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        os1 os1Var = new os1((byte) 5, context, this);
        this.x = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ap0((byte) 4, context, this));
        tx5Var.addView(this.x, euh.e(-1, -1, 119));
        tu7[] tu7VarArr = this.b;
        tu7VarArr[2].h = I0(context, 2);
        tu7VarArr[2].h.setAlpha(0.0f);
        tu7VarArr[2].h.setVisibility(8);
        tx5Var.addView(tu7VarArr[2].h, euh.c(-1.0f, -1));
        di0 baseSimpleGlass = getBaseSimpleGlass();
        os1 os1Var2 = this.x;
        gva gvaVar = this.simpleActionBar;
        ule uleVar = this.resourceProvider;
        baseSimpleGlass.n = tx5Var;
        baseSimpleGlass.o = os1Var2;
        baseSimpleGlass.a.c(os1Var2);
        baseSimpleGlass.l(tx5Var, gvaVar, uleVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new ci0(this, tx5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        nu7 nu7Var = new nu7(this, context);
        this.O = nu7Var;
        nu7Var.setImportantForAccessibility(2);
        tx5Var.addView(this.O, tx5Var.indexOfChild(this.simpleActionBar), euh.e(-1, 0, 48));
        nm3 nm3Var = new nm3(context, this.resourceProvider, (byte) 1);
        nm3Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        nm3Var.setPivotX(0.0f);
        nm3Var.setPivotY(0.0f);
        String M0 = fj6.M0(2131745365, null);
        l7 l7Var = nm3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(fj6.M0(2131745365, null));
        in0 c = getBaseSimpleGlass().c.c(nm3Var, null, false);
        c.q(Y0(false));
        nm3Var.setupBlurredBackground(c);
        nm3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new lu0(this, (byte) 15));
        nm3Var.setCloseButtonOnClickListener(new xt7(this, (byte) 0));
        nm3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new i25(this, (byte) 11));
        this.H = nm3Var;
        tx5Var.addView(nm3Var, tx5Var.indexOfChild(this.O), euh.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? cl4Var = new cl4(context, this.resourceProvider);
        in0 c2 = getBaseSimpleGlass().c.c(cl4Var, null, false);
        c2.q(Y0(true));
        c2.s(nm.M(18.0f));
        c2.r(nm.M(6.666f));
        cl4Var.setBlurredBackground(c2);
        cl4Var.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        cl4Var.setDelegate(new be3(this, (byte) 27));
        cl4Var.a(0, 0, fj6.M0(2131747839, null));
        cl4Var.a(1, 1, fj6.M0(2131754355, null));
        cl4Var.J.setItemAnimator(null);
        cl4Var.M.f();
        cl4Var.j(1.0f, 0);
        this.y = cl4Var;
        this.simpleActionBar.addView((View) cl4Var, euh.e(-2, -2, 1));
        kn0 kn0Var = this.J0;
        if (kn0Var == null) {
            a75 a75Var = new a75();
            this.a = a75Var;
            a75Var.a(getThemedColor(i2));
            kn0 kn0Var2 = new kn0(a75Var, a75Var, a75Var);
            this.J0 = kn0Var2;
            kn0Var = kn0Var2;
        }
        sn8 sn8Var = new sn8(context);
        this.L = sn8Var;
        in0 c3 = kn0Var.c(sn8Var, new bn0(i2, this.resourceProvider), false);
        c3.r(nm.M(8.0f));
        c3.s(nm.M(22.0f));
        this.L.setBackground(c3);
        u0i.b(this.L, 0.02f, 1.2f);
        w61 w61Var = new w61(this.resourceProvider, context, true);
        this.M = w61Var;
        w61Var.setUseWrapContent(true);
        this.M.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(fj6.M0(2131747825, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, euh.e(-2, -1, 17));
        this.L.setOnClickListener(new vt7(this, (byte) 0));
        tx5Var.addView(this.L, euh.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new tz(this, (byte) 15));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.k0;
        if (currentPosition != i3) {
            this.l0 = true;
            this.x.setPosition(i3);
            this.l0 = false;
        }
        return tx5Var;
    }

    public final void d2(int i) {
        su7 su7Var;
        if (!this.h && !this.Q && i == 1) {
            os1 os1Var = this.x;
            if (os1Var == null || os1Var.getCurrentPosition() == i) {
                tu7 tu7Var = this.b[i];
                HashSet hashSet = tu7Var.f;
                if (!hashSet.isEmpty() && (su7Var = tu7Var.h) != null && su7Var.getChildCount() != 0) {
                    su7 su7Var2 = tu7Var.h;
                    int round = Math.round(T0(i));
                    int height = su7Var2.getHeight() - su7Var2.getPaddingBottom();
                    View m = su7Var2.i3.m(0);
                    if (m == null || m.getTop() < round - nm.M(1.0f)) {
                        int i2 = -1;
                        if (su7Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < su7Var2.getChildCount(); i3++) {
                                View childAt = su7Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - nm.M(1.0f) && childAt.getBottom() <= nm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    v6f G = su7Var2.j3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof dc7) {
                                            String M1 = M1(((dc7) obj).k);
                                            if (hashSet.contains(M1)) {
                                                hashSet2.add(M1);
                                            }
                                        }
                                    }
                                }
                                hashSet.retainAll(hashSet2);
                                return;
                            }
                            return;
                        }
                    }
                    hashSet.clear();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!f1(z)) {
            tu7[] tu7VarArr = this.b;
            int length = tu7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    su7 su7Var = tu7VarArr[i].h;
                    if (nu8.B(su7Var) && su7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        os1 os1Var = this.x;
                        if (os1Var != null && !os1Var.s()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + iArr[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e1(int i, dc7 dc7Var) {
        float f;
        uu7 uu7Var = (uu7) this.Z.get(I1(i, dc7Var));
        if (uu7Var != null) {
            f = uu7Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void e2(int i) {
        tu7 tu7Var;
        su7 su7Var;
        fw7 fw7Var;
        if (i == 0 && fw7.f(this.currentAccount) && (su7Var = (tu7Var = this.b[i]).h) != null && su7Var.j3 != null) {
            int K02 = su7Var.i3.K0();
            int M0 = tu7Var.h.i3.M0();
            if (K02 >= 0) {
                int size = tu7Var.h.j3.H.size();
                while (true) {
                    fw7Var = this.u0;
                    if (K02 > M0 || K02 >= size) {
                        break;
                    }
                    v6f G = tu7Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof dc7) {
                            TLRPC.Message message = ((dc7) obj).k;
                            int i2 = fw7Var.a;
                            if (fw7.d(message) && fw7.f(i2) && !fw7Var.l) {
                                dw7.b(i2).c(new aw7(fw7Var, message, (byte) 1));
                            }
                        }
                    }
                    K02++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    v6f G2 = tu7Var.h.j3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof dc7) {
                            TLRPC.Message message2 = ((dc7) obj2).k;
                            int i5 = fw7Var.a;
                            if (fw7.d(message2) && fw7.f(i5) && !fw7Var.l) {
                                String g = fw7.g(message2);
                                if (!fw7Var.c.containsKey(g) && !fw7Var.d.containsKey(g)) {
                                    dw7.b(i5).c(new aw7(fw7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        su7 su7Var;
        tu7 tu7Var;
        if (fj6.a0 == z) {
            boolean z2 = this.R;
            tu7[] tu7VarArr = this.b;
            if (z2) {
                tu7Var = tu7VarArr[2];
            } else {
                os1 os1Var = this.x;
                if (os1Var != null) {
                    tu7Var = tu7VarArr[os1Var.getCurrentPosition()];
                } else {
                    su7Var = null;
                    if (!nu8.B(su7Var) && su7Var.r3) {
                        return true;
                    }
                }
            }
            su7Var = tu7Var.h;
            return !nu8.B(su7Var) ? false : false;
        }
        return false;
    }

    public final void g1(su7 su7Var) {
        this.s0 = null;
        if (this.b[1].h != su7Var) {
            return;
        }
        su7Var.j3.O(false);
        su7Var.B0(0);
        su7Var.setTranslationY(nm.M(12.0f));
        su7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(tu7 tu7Var) {
        su7 su7Var = tu7Var.h;
        if (su7Var != null) {
            su7Var.j3.O(true);
        }
        if (tu7Var.h != null && fw7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                tu7[] tu7VarArr = this.b;
                if (i < tu7VarArr.length) {
                    if (tu7VarArr[i] == tu7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                tu7Var.h.post(new wt7(this, i, (byte) 0));
            }
        }
    }

    public final void h1(int r28, defpackage.tu7 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.h1(int, tu7, android.content.Context, java.util.ArrayList):void");
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.h2(boolean):void");
    }

    public final void i1(int r29, defpackage.tu7 r30, defpackage.v6f r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.i1(int, tu7, v6f, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void i2(boolean z) {
        int i;
        ic9 ic9Var;
        nva nvaVar = this.P;
        if (nvaVar != null) {
            if (this.X) {
                i = 2131747843;
            } else {
                i = 2131747840;
            }
            nvaVar.setContentDescription(fj6.M0(i, null));
            lc9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                ic9 ic9Var2 = new ic9(2131624108, nm.M(24.0f), nm.M(24.0f));
                ic9Var2.N(iconView);
                ic9Var2.F(true);
                ic9Var2.h = true;
                ic9Var2.G(0);
                this.z0 = ic9Var2;
                ic9 ic9Var3 = new ic9(2131624105, nm.M(24.0f), nm.M(24.0f));
                ic9Var3.N(iconView);
                ic9Var3.F(true);
                ic9Var3.h = true;
                ic9Var3.G(0);
                this.A0 = ic9Var3;
            }
            if (this.X) {
                ic9Var = this.A0;
            } else {
                ic9Var = this.z0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(ic9Var);
                ic9Var.start();
                return;
            }
            ic9Var.stop();
            ic9Var.J(ic9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(ic9Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, v6f v6fVar, View view) {
        boolean z;
        final dc7 dc7Var;
        h16 h16Var;
        final int i2;
        int width;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        boolean z2;
        xu7 xu7Var = this;
        if (view instanceof hd4) {
            xu7Var.Z1((hd4) view);
            return Boolean.TRUE;
        }
        Object obj = v6fVar.H;
        if ((obj instanceof dc7) && (view instanceof yd4)) {
            yd4 yd4Var = (yd4) view;
            final dc7 dc7Var2 = (dc7) obj;
            ArrayList arrayList = (ArrayList) v6fVar.I;
            uu7 uu7Var = (uu7) xu7Var.Z.get(I1(i, dc7Var2));
            if (uu7Var == null) {
                uu7Var = xu7Var.Y;
            }
            if (!uu7Var.b() && xu7Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(dc7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                int i4 = 2131751280;
                if (!xu7Var.e1(i, dc7Var2)) {
                    if (xu7Var.getParentActivity() != null) {
                        Point point = nm.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -dc7.E0(dc7Var2.k));
                            bundle2.putInt("message_id", dc7Var2.j1());
                            if (xu7Var.getMessagesController().C(bundle2, xu7Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, xu7Var.resourceProvider, xu7Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(xu7Var.N0(12, new Runnable(xu7Var) {
                                        public final xu7 b;

                                        {
                                            this.b = xu7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            dc7 dc7Var3 = dc7Var2;
                                            int i5 = i;
                                            xu7 xu7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    xu7Var2.finishPreviewFragment();
                                                    xu7Var2.V1(i5, dc7Var3, true);
                                                    return;
                                                default:
                                                    xu7Var2.finishPreviewFragment();
                                                    xu7Var2.V1(i5, dc7Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(xu7Var) {
                                        public final xu7 b;

                                        {
                                            this.b = xu7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            dc7 dc7Var3 = dc7Var2;
                                            int i5 = i;
                                            xu7 xu7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    xu7Var2.finishPreviewFragment();
                                                    xu7Var2.V1(i5, dc7Var3, true);
                                                    return;
                                                default:
                                                    xu7Var2.finishPreviewFragment();
                                                    xu7Var2.V1(i5, dc7Var3, false);
                                                    return;
                                            }
                                        }
                                    }), euh.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(xu7Var.getParentActivity(), xu7Var.resourceProvider), euh.o(-1, 8));
                                }
                                final String L0 = xu7Var.L0(i, dc7Var2);
                                if (L0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String H0 = h2f.H0(L0, zArr, null);
                                    if (!zArr[0]) {
                                        i4 = 2131751279;
                                    }
                                    i3 = 2131744982;
                                    bundle = bundle2;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232083, fj6.a0(null, null, i4, H0), new Runnable(xu7Var) {
                                        public final xu7 b;

                                        {
                                            this.b = xu7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str = L0;
                                            xu7 xu7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    xu7Var2.K0(str);
                                                    return;
                                                default:
                                                    xu7Var2.K0(str);
                                                    return;
                                            }
                                        }
                                    }).setMultiline(false);
                                } else {
                                    bundle = bundle2;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    i3 = 2131744982;
                                }
                                if (!z && L0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232378, fj6.M0(i3, null), new Runnable(this) {
                                    public final xu7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.Q0(i, dc7Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.Q0(i, dc7Var2, arrayList2);
                                                return;
                                        }
                                    }
                                });
                                V0();
                                View view2 = this.fragmentView;
                                if (view2 != null && view2.getWidth() != 0) {
                                    if (this.I0 == null) {
                                        ub ubVar = new ub((byte) 23, getParentActivity(), this);
                                        this.I0 = ubVar;
                                        ubVar.setForeground(new ColorDrawable(so2.p(getThemedColor(yle.X5), 100)));
                                        this.I0.setImportantForAccessibility(2);
                                        this.I0.setOnClickListener(new vt7(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.I0, euh.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(yle.X5));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    this.I0.setVisibility(8);
                                    this.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                    this.I0.setAlpha(0.0f);
                                    this.I0.setVisibility(0);
                                    this.I0.bringToFront();
                                    X1(false);
                                }
                                B0(i, dc7Var2);
                                yv1 yv1Var = new yv1(bundle);
                                if (presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    yv1Var.sa = true;
                                } else {
                                    a1();
                                }
                            }
                        }
                    }
                } else {
                    final h16 K = h16.K(xu7Var, yd4Var);
                    if (z) {
                        Runnable runnable = new Runnable(xu7Var) {
                            public final xu7 b;

                            {
                                this.b = xu7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                dc7 dc7Var3 = dc7Var2;
                                int i5 = i;
                                h16 h16Var2 = K;
                                xu7 xu7Var2 = this.b;
                                xu7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        h16Var2.v();
                                        xu7Var2.V1(i5, dc7Var3, true);
                                        return;
                                    default:
                                        h16Var2.B = true;
                                        h16Var2.v();
                                        xu7Var2.V1(i5, dc7Var3, false);
                                        return;
                                }
                            }
                        };
                        xu7Var = this;
                        Runnable runnable2 = new Runnable(xu7Var) {
                            public final xu7 b;

                            {
                                this.b = xu7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                dc7 dc7Var3 = dc7Var2;
                                int i5 = i;
                                h16 h16Var2 = K;
                                xu7 xu7Var2 = this.b;
                                xu7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        h16Var2.v();
                                        xu7Var2.V1(i5, dc7Var3, true);
                                        return;
                                    default:
                                        h16Var2.B = true;
                                        h16Var2.v();
                                        xu7Var2.V1(i5, dc7Var3, false);
                                        return;
                                }
                            }
                        };
                        h16Var = K;
                        i2 = i;
                        dc7Var = dc7Var2;
                        h16Var.q(xu7Var.N0(22, runnable, runnable2));
                        h16Var.k();
                    } else {
                        dc7Var = dc7Var2;
                        h16Var = K;
                        i2 = i;
                    }
                    final String L02 = xu7Var.L0(i2, dc7Var);
                    if (L02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String H02 = h2f.H0(L02, zArr2, null);
                        if (!zArr2[0]) {
                            i4 = 2131751279;
                        }
                        h16Var.b(2131232083, fj6.a0(null, null, i4, H02), new Runnable(xu7Var) {
                            public final xu7 b;

                            {
                                this.b = xu7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str = L02;
                                xu7 xu7Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        xu7Var2.K0(str);
                                        return;
                                    default:
                                        xu7Var2.K0(str);
                                        return;
                                }
                            }
                        }, false);
                        h16Var.H();
                    }
                    h16Var.b(2131232378, fj6.M0(2131744982, null), new Runnable(xu7Var) {
                        public final xu7 b;

                        {
                            this.b = xu7Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.Q0(i2, dc7Var, arrayList2);
                                    return;
                                default:
                                    this.b.Q0(i2, dc7Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    xu7Var.fragmentView.getLocationInWindow(iArr);
                    int R0 = xu7Var.R0() + iArr[1];
                    int M = nm.M(72.0f) + ((xu7Var.fragmentView.getRootView().getHeight() - iArr[1]) - xu7Var.fragmentView.getHeight()) + xu7Var.K;
                    float M2 = (width - nm.M(16.0f)) / yd4Var.getWidth();
                    float M3 = nm.M(22.0f) / M2;
                    h16Var.Z(new qu7(M3, M2, xu7Var.getThemedColor(yle.X5)));
                    h16Var.C = nm.M(22.0f);
                    h16Var.y = true;
                    h16Var.z = true;
                    h16Var.D = 0.5f;
                    h16Var.l = (int) M3;
                    h16Var.k = 0;
                    h16Var.u = true;
                    h16Var.v = true;
                    h16Var.S = true;
                    h16Var.b0 = M2;
                    h16Var.c0 = true;
                    h16Var.a0 = true;
                    h16Var.W = R0;
                    h16Var.X = M;
                    h16Var.o0 = true;
                    h16Var.g0 = true;
                    h16Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void j2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.j2(int, boolean):void");
    }

    @Override
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        if (P0 == 2) {
            if (this.n0 == 0) {
                if (this.s0 == null) {
                    this.s0 = c2();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = rv7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((sj7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.o0);
                hashSet2.retainAll(hashSet);
                rv7.n(this.currentAccount, hashSet, hashSet2);
                this.n0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                rv7.l(this.currentAccount, new yt7(this, (byte) 1));
            }
        } else if (P0 == 3) {
            t0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                h2(true);
                hxd hxdVar = new hxd();
                hxdVar.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(hxdVar, new se7(this, hxdVar, (byte) 4)), this.classGuid);
            }
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].k) == null) {
            return;
        }
        frameLayout.setTranslationY(T0(i) - nm.M(4.0f));
    }

    public final void l1(org.telegram.tgnet.TLObject r18, defpackage.tu7 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.l1(org.telegram.tgnet.TLObject, tu7):void");
    }

    public final void l2(int i) {
        tu7 tu7Var;
        int j1;
        String str;
        tu7 tu7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        su7 su7Var = tu7Var2.h;
        int i2 = 0;
        while (su7Var != null && i2 < su7Var.getChildCount()) {
            View childAt = su7Var.getChildAt(i2);
            if (childAt instanceof yd4) {
                yd4 yd4Var = (yd4) childAt;
                if (yd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    dc7 message = yd4Var.getMessage();
                    float y = childAt.getY() + su7Var.getTranslationY();
                    we4 we4Var = (we4) tu7Var2.d.get(M1(message.k));
                    long E0 = dc7.E0(message.k);
                    Integer num = (Integer) tu7Var2.e.get(M1(message.k));
                    if (num != null) {
                        j1 = num.intValue();
                    } else {
                        j1 = message.j1();
                    }
                    int i3 = j1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = su7Var.getPaddingTop();
                    tu7Var = tu7Var2;
                    float height2 = su7Var.getHeight() - Math.max(su7Var.getPaddingBottom(), this.S);
                    if (we4Var == null) {
                        we4Var = K0;
                    }
                    dc7 message2 = yd4Var.getMessage();
                    if (!e1(i, message2)) {
                        str = "card";
                    } else {
                        uu7 uu7Var = (uu7) this.a0.get(I1(i, message2));
                        if (yd4Var.b0 && yd4Var.G0 > yd4Var.H0 && (uu7Var == null || uu7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    xe4 a = koh.a(E0, i3, j, y, height, paddingTop, height2, new we4(we4Var.a, we4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    tu7Var2 = tu7Var;
                }
            }
            tu7Var = tu7Var2;
            i2++;
            tu7Var2 = tu7Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof xad;
        tu7[] tu7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(tu7VarArr[0]);
            return;
        }
        xad xadVar = (xad) tLObject;
        int i = this.currentAccount;
        rv7 e = rv7.e(i);
        e.i = true;
        e.h = xadVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(xadVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(xadVar.selected);
                hashSet2.clear();
                hashSet2.addAll(xadVar.selected);
            }
        }
        h2(false);
        g2(tu7VarArr[0]);
    }

    public final void m2() {
        os1 os1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.H != null && (os1Var = this.x) != null && this.simpleActionBar != null) {
            int currentPosition = os1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float V1 = nm.V1(U1(currentPosition), U1(i), abs);
            float R0 = (R0() - nm.M(9.0f)) - V1;
            float U0 = U0();
            this.H.setTranslationY(nm.V1(R0, U0, this.I));
            this.x.setTranslationY((U0 - R0) * this.I);
            float V12 = nm.V1(1.0f - (V1 / nm.M(48.0f)), 1.0f, this.I);
            this.H.setAlpha(V12);
            nm3 nm3Var = this.H;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            nm3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            nm3 nm3Var2 = this.H;
            if (this.I > 0.0f) {
                f = nm.M(1.0f);
            } else {
                f = 0.0f;
            }
            nm3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            lu7 lu7Var = this.y;
            if (lu7Var != null) {
                lu7Var.setAlpha(f3);
            }
            mva mvaVar = this.W;
            if (mvaVar != null) {
                mvaVar.setAlpha(f3);
                mva mvaVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                mvaVar2.setVisibility(i3);
                gva gvaVar = this.simpleActionBar;
                if (gvaVar != null) {
                    gvaVar.setMenuPillAlpha(f3);
                }
            }
            View backButton = this.simpleActionBar.getBackButton();
            if (backButton != null) {
                backButton.setAlpha(f3);
                if (f3 > 0.0f) {
                    i4 = 0;
                }
                backButton.setVisibility(i4);
                this.simpleActionBar.invalidate();
            }
            k2(0);
            k2(1);
        }
    }

    public final void n1(org.telegram.tgnet.TLObject r18, defpackage.tu7 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.n1(org.telegram.tgnet.TLObject, tu7, int, boolean, java.lang.String, boolean):void");
    }

    public final zu7 o0(int i) {
        boolean z;
        if (i >= 0) {
            zu7[] zu7VarArr = this.y0;
            if (i < zu7VarArr.length) {
                if (zu7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zu7VarArr[i] = new zu7(i2, z);
                }
                return zu7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void o1(tu7 tu7Var, int i, xm7 xm7Var) {
        boolean z;
        if (!this.h) {
            tu7Var.D = false;
            tu7Var.E = true;
            if (xm7Var != null) {
                ArrayList arrayList = xm7Var.c;
                ArrayList arrayList2 = xm7Var.b;
                ArrayList arrayList3 = xm7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().o4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().h4(arrayList, true);
                }
                if (i == 0 && this.i0 == 0) {
                    this.i0 = xm7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !tu7Var.u) {
                    tu7Var.A = true;
                }
                if (tu7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        q0(tu7Var, (TLRPC.Message) obj, -1);
                    }
                    tu7Var.I = xm7Var.d;
                    tu7Var.J = xm7Var.e;
                    tu7Var.u = true;
                    su7 su7Var = tu7Var.h;
                    if (su7Var != null) {
                        su7Var.j3.O(false);
                        if (i == 0) {
                            su7 su7Var2 = this.b[0].h;
                            String string = mk7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                            if (su7Var2 != null) {
                                f8f f8fVar = su7Var2.j3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= f8fVar.H.size()) {
                                            break;
                                        }
                                        v6f G = f8fVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof dc7) && string.equals(M1(((dc7) obj2).k))) {
                                                su7Var2.i3.g1(i3, mk7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        tu7Var.h.post(new wt7(this, i, (byte) 4));
                    }
                    A1(i);
                    return;
                }
            }
            if (!tu7Var.u) {
                y1(i, false);
            } else if (tu7Var.G) {
                A1(i);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                E0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).w()) {
            return;
        }
        a1();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ex7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ex7.R);
        getNotificationCenter().b(this, ex7.S);
        getNotificationCenter().b(this, ex7.W3);
        this.t0 = getMessagesController().J3();
        getNotificationCenter().b(this, ex7.r);
        w1();
        this.k0 = rv7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new cnd((byte) 23), new vx0(i2, (byte) 3));
        this.i0 = mk7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ue4[] ue4VarArr = this.c0;
            if (i >= ue4VarArr.length) {
                break;
            }
            int i3 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            ue4VarArr[i] = new ue4(i3, str);
            i++;
        }
        nm.i3(this.d0, 100L);
        String i4 = ve4.i(this.currentAccount);
        if (i4 != null) {
            ve4.e.postRunnable(new ow2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ue4[] ue4VarArr;
        tu7[] tu7VarArr;
        HashMap hashMap = this.G0;
        for (wu7 wu7Var : hashMap.values()) {
            getFileLoader().f(wu7Var.b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        nm.r(this.d0);
        ff4 ff4Var = this.e0;
        ff4Var.e &= ff4Var.d;
        ff4Var.b();
        for (ue4 ue4Var : this.c0) {
            ue4Var.a.b(false);
            ue4Var.a();
        }
        sza szaVar = this.Y.c;
        if (szaVar != null) {
            szaVar.d();
        }
        for (uu7 uu7Var : this.Z.values()) {
            sza szaVar2 = uu7Var.c;
            if (szaVar2 != null) {
                szaVar2.d();
            }
        }
        for (uu7 uu7Var2 : this.a0.values()) {
            sza szaVar3 = uu7Var2.c;
            if (szaVar3 != null) {
                szaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        xt7 xt7Var = this.V;
        if (xt7Var != null) {
            nm.r(xt7Var);
        }
        getNotificationCenter().n(this, ex7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ex7.R);
        getNotificationCenter().n(this, ex7.S);
        getNotificationCenter().n(this, ex7.W3);
        getNotificationCenter().n(this, ex7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (tu7 tu7Var : this.b) {
            hu7 hu7Var = tu7Var.K;
            if (hu7Var != null) {
                nm.r(hu7Var);
                tu7Var.K.run();
            }
            tu7Var.h = null;
            tu7Var.i = null;
            tu7Var.j = null;
            tu7Var.k = null;
            tu7Var.l = null;
            tu7Var.m = null;
            tu7Var.n = null;
            tu7Var.o = null;
            tu7Var.p = null;
            tu7Var.q = null;
            tu7Var.r = null;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.j0) {
            R1();
        }
    }

    @Override
    public final void onResume() {
        os1 os1Var;
        super.onResume();
        lr5 lr5Var = this.parentLayout;
        if (lr5Var == null || !((ActionBarLayout) lr5Var).w()) {
            a1();
        }
        C0();
        if (this.g0 && (os1Var = this.x) != null) {
            A1(os1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            a75 a75Var = this.a;
            if (a75Var != null) {
                a75Var.a(getThemedColor(yle.X5));
            }
            nm3 nm3Var = this.H;
            if (nm3Var != null) {
                nm3Var.updateColors();
            }
            getThemedColor(yle.h6);
            for (int i = 0; i < 2; i++) {
                tu7 tu7Var = this.b[i];
                int i2 = yle.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = tu7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = tu7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = tu7Var.m;
                if (linearLayout != null) {
                    int M = nm.M(19.0f);
                    int themedColor2 = getThemedColor(yle.xi);
                    int q1 = yle.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(yle.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            a1();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        ub ubVar = this.I0;
        if (ubVar != null && ubVar.getVisibility() == 0) {
            ub ubVar2 = this.I0;
            if (z) {
                f = 1.0f - f;
            }
            ubVar2.setAlpha(f);
        }
    }

    public final zd4 p1(Context context, boolean z) {
        return new zd4(this.resourceProvider, context, !z);
    }

    public final boolean q0(tu7 tu7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = dc7.E0(message) + ":" + message.id;
            HashSet hashSet = tu7Var.b;
            ArrayList arrayList = tu7Var.a;
            if (hashSet.add(str)) {
                dc7 dc7Var = new dc7(this.currentAccount, message, false, false);
                if (tu7Var == this.b[2]) {
                    dc7Var.a6(this.U, true);
                }
                HashMap hashMap = tu7Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = dc7.E0(dc7Var.k);
                    long j = dc7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = tu7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof dc7) {
                            dc7 dc7Var2 = (dc7) obj;
                            TLRPC.Message message2 = dc7Var2.k;
                            if (message2.grouped_id == j && dc7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(dc7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = zt6.t(dc7Var2);
                                }
                                arrayList2.add(dc7Var);
                                Collections.sort(arrayList2, new il7((byte) 5));
                                if (TextUtils.isEmpty(dc7Var2.k.message) && !TextUtils.isEmpty(dc7Var.k.message)) {
                                    identityHashMap.remove(dc7Var2);
                                    arrayList.set(i2, dc7Var);
                                } else {
                                    dc7Var = dc7Var2;
                                }
                                identityHashMap.put(dc7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(dc7Var);
                    return true;
                }
                arrayList.add(i, dc7Var);
                return true;
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, hxd hxdVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (mob.d(psb.boolTrue, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(hxdVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = hxdVar.category_ids;
            xad f = rv7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                rv7.e(i).r(i);
            }
            this.s = true;
            tu7[] tu7VarArr = this.b;
            for (int size = tu7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (tu7VarArr[0].a.get(size) instanceof z2c) {
                    tu7VarArr[0].a.remove(size);
                }
            }
            g2(tu7VarArr[0]);
            o41 Q = v41.b0(this).Q(2131623990, 36, fj6.M0(2131747833, null));
            t31 t31Var = Q.e;
            Q.l = true;
            t31Var.pillStyle = true;
            t31Var.f();
            if (t31Var instanceof v31) {
                int themedColor = getThemedColor(yle.qj);
                ((v31) t31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            mob.w(null, 2131747834, v41.b0(this), null);
        }
        h2(true);
    }

    @Override
    public final void r(b4g b4gVar) {
        int i = b4gVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void r1() {
        nk5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        if (!mk7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            mk7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        rv7 e = rv7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        rv7.l(this.currentAccount, new yt7(this, (byte) 1));
    }

    public final void s1(h16 h16Var, yu7 yu7Var) {
        h16Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            trc trcVar = yu7Var.b;
            v41 b0 = v41.b0(this);
            ule uleVar = this.resourceProvider;
            xt7 xt7Var = new xt7(this, (byte) 6);
            gu7 gu7Var = new gu7(this, yu7Var, (byte) 3);
            int i2 = ml9.u1;
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = trcVar.random_id;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new e95(parentActivity, uleVar, 0L, bArr, gu7Var, b0, xt7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            rv7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        if (!mk7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            mk7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        rv7 e = rv7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            rv7.k(this.currentAccount, new yt7(this, (byte) 0));
        } else {
            nm.i3(new xt7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = rv7.g(this.currentAccount);
        if (g == null) {
            g = rv7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(fw7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        float Z02;
        float max;
        pu7 pu7Var = this.b0[i];
        su7 su7Var = this.b[i].h;
        if (pu7Var != null && su7Var != null && (m = su7Var.i3.m(pu7Var.e)) != null) {
            boolean z = pu7Var.h;
            uu7 uu7Var = this.Y;
            if (z) {
                float Z03 = Z0(m, -1.0f);
                float f = pu7Var.i - (pu7Var.j * Z03);
                float f2 = pu7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (uu7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = pu7Var.n;
                float f4 = 1.0f - max;
                Z0 = f3 - (Math.max(0.0f, f3 - pu7Var.l) * f4);
                float f5 = pu7Var.o;
                float max2 = (Math.max(0.0f, pu7Var.m - f5) * f4) + f5;
                if (f + Z03 > max2) {
                    f = max2 - Z03;
                }
                if (f >= Z0) {
                    Z0 = f;
                }
            } else {
                if (!pu7Var.d) {
                    pu7Var.b = Math.round(Z02) - ((pu7Var.f + pu7Var.g) - (Z0(m, uu7Var.b) / 2.0f));
                    pu7Var.d = true;
                }
                Z0 = ((pu7Var.f + pu7Var.g) - (Z0(m, -1.0f) / 2.0f)) + pu7Var.b;
            }
            pu7Var.a = Z0;
            pu7Var.c = true;
            su7Var.i3.g1(pu7Var.e, Math.round(Z0) - su7Var.getPaddingTop());
        }
    }

    public final void u1(String str) {
        if (str.equals(fw7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            wwh.b(this, ne4.S, fw7.l(this.currentAccount), new HashSet(hashSet), null, new yt7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        tu7[] tu7VarArr;
        for (tu7 tu7Var : this.b) {
            if (tu7Var.h != null) {
                for (int i = 0; i < tu7Var.h.getChildCount(); i++) {
                    View childAt = tu7Var.h.getChildAt(i);
                    if (childAt instanceof yd4) {
                        ((yd4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (!this.h && !mk7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            mk7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.Y0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.g3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void x0(ye4 ye4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(ye4Var, z, z2);
        ve4.c(this.currentAccount, ye4Var, str);
    }

    public final void x1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod<>(), new bu7(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void y() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            os1 os1Var = this.x;
            if (os1Var != null) {
                i = os1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            tu7[] tu7VarArr = this.b;
            if (tu7VarArr[i].h != null) {
                if (i == 1 && tu7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().s1(arrayList, arrayList2, true, true);
    }

    public final void y1(int i, boolean z) {
        boolean z2;
        TLMethod<?> tLMethod;
        c3c c3cVar;
        mu7 mu7Var;
        tu7 tu7Var = this.b[i];
        if (!this.h) {
            if (tu7Var.t) {
                tu7Var.x |= z;
            } else if (z || !tu7Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !tu7Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                tu7Var.y = z;
                tu7Var.z = z;
                if (z) {
                    tu7Var.f.clear();
                    tu7Var.H = false;
                    if (i == 0 || i == 1) {
                        j2(i, true);
                    }
                }
                if (z && (mu7Var = tu7Var.j) != null) {
                    mu7Var.setRefreshing(true);
                }
                tu7Var.t = true;
                tu7Var.B = false;
                tu7Var.w = false;
                g2(tu7Var);
                if (z) {
                    P1(i);
                }
                if (i == 0 && tu7Var.A) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 0 && i != 2) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.limit = 30;
                    if (z) {
                        c3cVar = null;
                    } else {
                        c3cVar = tu7Var.I;
                    }
                    tLMethod2.offset_position = c3cVar;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.limit = 30;
                    if (i == 2) {
                        tLMethod3.query = str;
                    }
                    tLMethod3.refresh = z2;
                    tu7Var.A = false;
                    tLMethod = tLMethod3;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new dg1(this, tu7Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        tu7 tu7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            wu7 wu7Var = (wu7) ((Map.Entry) it.next()).getValue();
            if (wu7Var.c == i) {
                ArrayList arrayList = tu7Var.a;
                dc7 dc7Var = wu7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == dc7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(wu7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(tu7 tu7Var) {
        su7 su7Var;
        int i;
        int i2;
        if (!this.h && (su7Var = tu7Var.h) != null) {
            int K02 = su7Var.i3.K0();
            int M0 = tu7Var.h.i3.M0();
            if (K02 >= 0) {
                TLRPC.Message message = null;
                while (K02 <= M0) {
                    v6f G = tu7Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof dc7) {
                            TLRPC.Message message2 = ((dc7) obj).k;
                            if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K02++;
                }
                if (message != null) {
                    ?? tLObject = new TLObject();
                    tLObject.date = message.date;
                    tLObject.peer = message.peer_id;
                    tLObject.id = message.id;
                    if (d1(tLObject, tu7Var.J)) {
                        tu7Var.J = tLObject;
                        cn7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new kh7(messagesStorage, tu7Var.I, tu7Var.J, (byte) 10));
                        j2(1, true);
                        hu7 hu7Var = tu7Var.K;
                        if (hu7Var != null) {
                            nm.r(hu7Var);
                        }
                        hu7 hu7Var2 = new hu7(this, tu7Var, (byte) 1);
                        tu7Var.K = hu7Var2;
                        nm.i3(hu7Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final void z() {
    }
}
