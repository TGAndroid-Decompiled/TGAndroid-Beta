package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.o;
public final class zn9 {
    public int A;
    public final int B;
    public int C;
    public wqb D;
    public bd2 E;
    public vc2 F;
    public v51 G;
    public Paint H;
    public qnb I;
    public uc6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public zn9 P;
    public View Q;
    public hsa R;
    public int S;
    public int T;
    public mn U;
    public float V;
    public vm9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final s67 b;
    public TL_iv.RichMessage c;
    public boolean d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public Drawable i;
    public final HashMap j;
    public final HashMap k;
    public final ArrayList l;
    public final HashMap m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public CharSequence q;
    public zk7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final td9 y;
    public final wn3 z;

    public zn9(int i, int i2, wqb wqbVar) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.w = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.x = textPaint2;
        this.y = new td9(null);
        this.z = new wn3((byte) 8);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = wqbVar;
        int i3 = rha.S0;
        this.M = i3;
        this.N = hm.p;
        textPaint.setTextSize(hm.L(i3));
        textPaint2.setTextSize(hm.L(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(TL_iv.pageBlockOrderedList pageblockorderedlist, TL_iv.PageListOrderedItem pageListOrderedItem, int i) {
        if (!TextUtils.isEmpty(pageListOrderedItem.num)) {
            boolean endsWith = pageListOrderedItem.num.endsWith(".");
            String str = pageListOrderedItem.num;
            if (endsWith) {
                return str;
            }
            return te4.o(str, ".");
        } else if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return mk9.l(new StringBuilder(), pageListOrderedItem.value, ".");
        } else {
            if (TLObject.hasFlag(pageblockorderedlist.flags, 1)) {
                StringBuilder sb = new StringBuilder();
                int i2 = pageblockorderedlist.start;
                if (pageblockorderedlist.reversed) {
                    i = -i;
                }
                sb.append(i2 + i);
                sb.append(".");
                return sb.toString();
            }
            return (i + 1) + ".";
        }
    }

    public static boolean N(int i, List list) {
        if (i > 0 && (list.get(i - 1) instanceof TL_iv.pageBlockParagraph)) {
            return true;
        }
        return false;
    }

    public static int Q(int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        return (i & (-16)) | i2;
    }

    public static void Y(StringBuilder sb, ArrayList arrayList, ArrayList arrayList2) {
        int i = 0;
        while (i < arrayList.size() && i < arrayList2.size() && arrayList.get(i) == arrayList2.get(i)) {
            i++;
        }
        while (arrayList.size() > i) {
            sb.append("</blockquote>");
            arrayList.remove(arrayList.size() - 1);
        }
        while (arrayList.size() < arrayList2.size()) {
            sb.append("<blockquote>");
            arrayList.add((sm9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        wn9[] wn9VarArr;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (wn9 wn9Var : (wn9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wn9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(wn9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(wn9Var);
            if (spanEnd > spanStart) {
                int i2 = wn9Var.b;
                if ((i2 & 16) != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 32) != 0) {
                    i |= 2;
                }
                if ((i2 & 64) != 0) {
                    i |= 16;
                }
                if ((i2 & 128) != 0) {
                    i |= 8;
                }
                if ((i2 & 256) != 0) {
                    i |= 4;
                }
                if ((i2 & 2048) != 0) {
                    i |= 16384;
                }
                if ((i2 & 4096) != 0) {
                    i |= 32768;
                }
                if ((i2 & 8192) != 0) {
                    i |= 65536;
                }
                if (i != 0) {
                    ?? obj = new Object();
                    obj.a = i;
                    spannableStringBuilder.setSpan(new tpb(obj, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        String str;
        String str2;
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            ol9.g(sb2, Z);
            String sb3 = sb2.toString();
            if (sb3.isEmpty()) {
                return;
            }
            if (z) {
                str = "<cite>";
            } else {
                str = "<p>";
            }
            sb.append(str);
            sb.append(sb3);
            if (z) {
                str2 = "</cite>";
            } else {
                str2 = "</p>";
            }
            sb.append(str2);
        }
    }

    public static void d(StringBuilder sb, ArrayList arrayList) {
        String str;
        while (!arrayList.isEmpty()) {
            if (((Boolean) te4.l(1, arrayList)).booleanValue()) {
                str = "</ol>";
            } else {
                str = "</ul>";
            }
            sb.append(str);
        }
    }

    public static defpackage.k67[] e(float[] r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn9.e(float[]):k67[]");
    }

    public static int q(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return 1;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return 2;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return 3;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return 4;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return 5;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return 6;
        }
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks)) {
            return 9;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return 12;
        }
        if (pageBlock instanceof TL_iv.pageBlockFooter) {
            return 7;
        }
        return 0;
    }

    public static String w(TL_iv.RichText richText) {
        StringBuilder sb = new StringBuilder();
        x(richText, sb);
        return sb.toString();
    }

    public static void x(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
        } else if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            if (!ep9.j(textdiff.text)) {
                x(textdiff.text, sb);
            } else if (!ep9.j(textdiff.old_text)) {
                x(textdiff.old_text, sb);
            }
        } else if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                x(richText.texts.get(i), sb);
            }
        } else {
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                x(richText2, sb);
            }
        }
    }

    public static spb y(int i) {
        ?? obj = new Object();
        obj.a = i;
        return obj;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        if ((peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0)) {
            return true;
        }
        return false;
    }

    public final boolean A() {
        bd2 bd2Var = this.E;
        if (bd2Var != null && bd2Var.hb > 0) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        dn dnVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                mpb mpbVar = (mpb) arrayList.get(i);
                if ((mpbVar instanceof yn9) && (dnVar = ((yn9) mpbVar).F) != null && !dnVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        s67 s67Var = this.b;
        if (s67Var != null && s67Var.P2() && !s67Var.O3()) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        s67 s67Var = this.b;
        if (s67Var != null && s67Var.O3()) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        zk7 zk7Var = this.r;
        if (zk7Var != null && zk7Var.h) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        bd2 bd2Var = this.E;
        if (bd2Var != null && bd2Var.L2()) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        mpb[] K;
        vm9 vm9Var = this.W;
        if (vm9Var != null && (K = vm9Var.K()) != null) {
            for (mpb mpbVar : K) {
                if (mpbVar instanceof yn9) {
                    yn9 yn9Var = (yn9) mpbVar;
                    if (yn9Var.N != null || yn9Var.R != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage != null && richMessage.rtl) {
            return true;
        }
        return false;
    }

    public final void I(zn9 zn9Var) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        int i;
        int i2;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                vm9 vm9Var = (vm9) arrayList.get(i3);
                View view2 = vm9Var.W;
                if (view2 != null && view2 == view) {
                    vm9Var.U();
                    CheckBoxBase checkBoxBase = vm9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    vm9Var.W = null;
                }
            }
        }
        this.e.clear();
        this.f.clear();
        arrayList.clear();
        this.h.clear();
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q = "";
        this.M = rha.S0;
        this.N = hm.p;
        this.w.setTextSize(hm.L(rha.S0));
        this.x.setTextSize(hm.L(rha.S0));
        this.d = false;
        this.c = null;
        s67 s67Var = this.b;
        if (s67Var != null && s67Var.k != null && s67Var.E0() != null) {
            TL_iv.RichMessage E0 = s67Var.E0();
            this.c = E0;
            this.d = E0.part;
            this.P = zn9Var;
            int i4 = 0;
            while (i4 < this.c.blocks.size()) {
                TL_iv.PageBlock pageBlock = this.c.blocks.get(i4);
                zn9 zn9Var2 = this;
                vm9 j = zn9Var2.j(pageBlock, 0, new Rect(), 0, N(i4, this.c.blocks));
                if ((j instanceof pn9) && (((z3 = pageBlock instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock))) {
                    pn9 pn9Var = (pn9) j;
                    if (i4 == 0 && z3) {
                        i = 0;
                    } else {
                        i = pn9Var.a0;
                    }
                    if (i4 == zn9Var2.c.blocks.size() - 1) {
                        i2 = 0;
                    } else {
                        i2 = pn9Var.b0;
                    }
                    pn9Var.i0(i, i2);
                }
                i4++;
                this = zn9Var2;
            }
            zn9 zn9Var3 = this;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                vm9 vm9Var2 = (vm9) arrayList.get(i5);
                if ((vm9Var2 instanceof pn9) && vm9Var2.w > 0) {
                    if (i5 > 0 && ((vm9) arrayList.get(i5 - 1)).w > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i6 = i5 + 1;
                    if (i6 < arrayList.size() && ((vm9) arrayList.get(i6)).w > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pn9 pn9Var2 = (pn9) vm9Var2;
                    float f2 = 6.0f;
                    if (z) {
                        f = 3.0f;
                    } else {
                        f = 6.0f;
                    }
                    int L = hm.L(f);
                    if (z2) {
                        f2 = 3.0f;
                    }
                    pn9Var2.i0(L, hm.L(f2));
                }
            }
            zn9Var3.P = null;
            if (zn9Var3.r != null) {
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((vm9) arrayList.get(i7)).L = zn9Var3.r;
                }
                zn9Var3.r.k(zn9Var3.p());
            }
            if (view != null) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    ((vm9) arrayList.get(i8)).m(view);
                }
            }
            zn9Var3.P();
            zn9Var3.W();
        }
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        if (this.c == richMessage && this.M == rha.S0 && Math.abs(this.N - hm.p) <= 0.1f && i == this.B) {
            return false;
        }
        return true;
    }

    public final boolean L(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn9.L(android.view.MotionEvent):boolean");
    }

    public final ArrayList O(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0) {
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                sm9 sm9Var = (sm9) obj;
                if (i >= sm9Var.a && i <= sm9Var.b) {
                    arrayList.add(sm9Var);
                }
            }
            Collections.sort(arrayList, new jo7((byte) 16));
        }
        return arrayList;
    }

    public final void P() {
        ArrayList arrayList;
        this.A = 0;
        this.C = 0;
        ArrayList arrayList2 = this.n;
        arrayList2.clear();
        ArrayList arrayList3 = this.o;
        arrayList3.clear();
        ArrayList arrayList4 = this.p;
        arrayList4.clear();
        int i = 0;
        while (true) {
            arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            this.C = Math.max(this.C, ((vm9) arrayList.get(i)).J());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vm9 vm9Var = (vm9) arrayList.get(i2);
            if (vm9Var instanceof on9) {
                on9 on9Var = (on9) vm9Var;
                int i3 = this.C;
                int i4 = on9Var.f0;
                int i5 = on9Var.e0;
                Rect rect = on9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                on9Var.g0 = max;
                zlb zlbVar = on9Var.Y;
                zlbVar.setRenderWidth(max);
                on9Var.h0 = zlbVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            vm9 vm9Var2 = (vm9) arrayList.get(i7);
            boolean R = vm9Var2.R();
            vm9Var2.N = i6;
            vm9Var2.O = 0;
            vm9Var2.R = R;
            Rect rect2 = vm9Var2.b;
            vm9Var2.Y(rect2.left, rect2.top + i6, i7);
            if (R) {
                mpb[] K = vm9Var2.K();
                if (K != null) {
                    for (mpb mpbVar : K) {
                        if (mpbVar != null && mpbVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(mpbVar);
                            CharSequence text = mpbVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int H = vm9Var2.H();
                vm9Var2.O = H;
                i6 += H;
            }
        }
        this.A = i6;
        this.q = sb;
    }

    public final void R(int i, int i2) {
        if (this.S != i || this.T != i2) {
            this.S = i;
            this.T = i2;
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i3 < arrayList.size()) {
                    vm9 vm9Var = (vm9) arrayList.get(i3);
                    if (vm9Var instanceof bn9) {
                        bn9 bn9Var = (bn9) vm9Var;
                        yn9 yn9Var = bn9Var.Y;
                        yn9Var.c = (hm.L(53.0f) + (bn9Var.T - bn9Var.a.S)) - yn9Var.f;
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S(bd2 bd2Var, vc2 vc2Var) {
        this.E = bd2Var;
        this.F = vc2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (characterStyle instanceof wn9) {
            int i3 = ((wn9) characterStyle).b;
            wn9[] wn9VarArr = (wn9[]) spannableStringBuilder.getSpans(i, i2, wn9.class);
            if (wn9VarArr != null && wn9VarArr.length > 0) {
                Arrays.sort(wn9VarArr, Comparator$CC.comparingInt(new ko1(spannableStringBuilder, (byte) 2)));
                for (int i4 = 0; i4 < wn9VarArr.length; i4++) {
                    int spanStart = spannableStringBuilder.getSpanStart(wn9VarArr[i4]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(wn9VarArr[i4]);
                    if (spanStart > i) {
                        U(spannableStringBuilder, i, spanStart, i3);
                    }
                    i = Math.max(i, spanEnd);
                }
                if (i < i2) {
                    U(spannableStringBuilder, i, i2, i3);
                    return;
                }
                return;
            }
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
    }

    public final void U(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        boolean z;
        while (i < i2) {
            int nextSpanTransition = spannableStringBuilder.nextSpanTransition(i, i2, URLSpan.class);
            if (((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0) {
                z = true;
            } else {
                z = false;
            }
            spannableStringBuilder.setSpan(new wn9(this, i3, z), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(zk7 zk7Var) {
        this.r = zk7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((vm9) arrayList.get(i)).L = zk7Var;
                arrayList.get(i);
                ((vm9) arrayList.get(i)).getClass();
                i++;
            } else {
                return;
            }
        }
    }

    public final void W() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((vm9) arrayList.get(i)).c0();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        vm9 vm9Var = (vm9) arrayList.get(0);
        if (!(vm9Var instanceof in9) && !(vm9Var instanceof un9) && !(vm9Var instanceof an9) && !(vm9Var instanceof mn9) && !(vm9Var instanceof fp9)) {
            return false;
        }
        return true;
    }

    public final void a0(int i) {
        yn9 yn9Var;
        View view;
        boolean z;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 < arrayList.size()) {
                mpb mpbVar = (mpb) arrayList.get(i2);
                if ((mpbVar instanceof yn9) && (view = (yn9Var = (yn9) mpbVar).T) != null) {
                    hn.release(view, yn9Var.F);
                    yn9Var.F = null;
                    View view2 = yn9Var.T;
                    if (yn9Var.a.v && !yn9Var.w) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yn9Var.F = hn.update(i, view2, z, (dn) null, yn9Var.b);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b(View view) {
        View view2 = this.Q;
        if (view != view2) {
            if (view2 != null) {
                f(view2);
            }
            this.Q = view;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i < arrayList.size()) {
                    ((vm9) arrayList.get(i)).m(view);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.Chat r10, org.telegram.tgnet.TLRPC.User r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn9.c(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):void");
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 == view && view2 != null) {
            hsa hsaVar = this.R;
            if (hsaVar != null) {
                hsaVar.b(view);
                this.R = null;
            }
            this.Q = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i >= arrayList.size()) {
                    break;
                }
                vm9 vm9Var = (vm9) arrayList.get(i);
                View view3 = vm9Var.W;
                if (view3 != null && view3 == view) {
                    vm9Var.U();
                    CheckBoxBase checkBoxBase = vm9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    vm9Var.W = null;
                }
                i++;
            }
            if (view == this.E) {
                this.E = null;
                this.F = null;
            }
        }
    }

    public final void g(Canvas canvas, int i, int i2, id2 id2Var) {
        int i3;
        boolean z;
        float f;
        float f2;
        zn9 zn9Var;
        id2 id2Var2;
        int i4;
        int i5;
        boolean z2;
        vc2 vc2Var;
        R(i, i2);
        if (D()) {
            i3 = brb.Yc;
        } else {
            i3 = brb.Xc;
        }
        this.w.linkColor = brb.v0(i3, this.D);
        boolean z3 = this.d;
        int min = Math.min(this.A, hm.L(900.0f));
        if (z3) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, 255, 31);
        }
        bd2 bd2Var = this.E;
        boolean z4 = false;
        if (bd2Var != null && bd2Var.Fc > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f3 = bd2Var.Dc - bd2Var.u0;
            f2 = bd2Var.Fc + f3;
            f = f3;
            id2Var2 = id2Var;
            zn9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            zn9Var = this;
            id2Var2 = id2Var;
        }
        zn9Var.h(canvas, id2Var2, z, f, f2);
        if (z3) {
            RectF rectF = hm.P;
            rectF.set(-i, min - hm.L(32.0f), this.C + i2, min);
            this.z.r(canvas, rectF, 3, 1.0f);
            canvas.restore();
            if (D()) {
                i4 = brb.Ob;
            } else {
                i4 = brb.Bd;
            }
            int v0 = brb.v0(i4, this.D);
            if (this.I == null) {
                this.I = new qnb(nd6.M0(2131745035, null), 16.0f, hm.o());
            }
            v51 v51Var = this.G;
            if (v51Var == null) {
                this.G = new v51(this.Q, 1.5f, 2.0f);
            } else {
                View view = v51Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    v51Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(brb.p1(0.1f, v0));
            float f4 = this.I.c;
            int i6 = this.C;
            float f5 = (((i6 + i5) + this.T) / 2.0f) - this.S;
            float L = hm.L(4.0f) + min;
            float L2 = (((this.C + this.S) + this.T) - hm.L(24.0f)) / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - L2, L, f5 + L2, hm.L(42.0f) + L);
            bd2 bd2Var2 = this.E;
            if (bd2Var2 != null && (vc2Var = this.F) != null && vc2Var.k1(bd2Var2, 7)) {
                z2 = true;
            } else {
                z2 = false;
            }
            uc6 uc6Var = this.J;
            if (uc6Var != null && !z2 && !uc6Var.c() && !this.J.d()) {
                this.J.a();
            }
            uc6 uc6Var2 = this.J;
            if (uc6Var2 == null) {
                if (z2) {
                    uc6 uc6Var3 = new uc6();
                    this.J = uc6Var3;
                    uc6Var3.x.setStrokeWidth(hm.L(1.25f));
                    this.J.D = true;
                }
            } else if (z2 && (uc6Var2.c() || this.J.d())) {
                uc6 uc6Var4 = this.J;
                uc6Var4.b = -1L;
                uc6Var4.c = -1L;
            }
            uc6 uc6Var5 = this.J;
            if (uc6Var5 != null) {
                uc6Var5.g(brb.p1(0.1f, v0), brb.p1(0.3f, v0), brb.p1(0.3f, v0), brb.p1(1.2f, v0));
            }
            float a = this.G.a(0.075f);
            if (a != 1.0f) {
                z4 = true;
            }
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, hm.L(8.0f), hm.L(8.0f), this.H);
            uc6 uc6Var6 = this.J;
            if (uc6Var6 != null && !uc6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, v0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, id2 id2Var, boolean z, float f, float f2) {
        boolean z2;
        float f3;
        View view;
        float f4;
        float f5;
        boolean z3;
        boolean z4;
        float f6;
        float f7;
        float R1;
        Canvas canvas2;
        bn9 bn9Var;
        float f8;
        float f9;
        float f10;
        int i;
        int i2;
        boolean z5;
        float f11;
        float f12;
        float f13;
        int H;
        float f14;
        float f15;
        int i3;
        float f16;
        int H2;
        int i4;
        Canvas canvas3 = canvas;
        float f17 = 0.0f;
        float f18 = 1.0f;
        int i5 = 0;
        if (!this.h.isEmpty()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                int i7 = i6 + 1;
                sm9 sm9Var = (sm9) arrayList.get(i6);
                int r = r(sm9Var.a, id2Var);
                int i8 = sm9Var.b;
                ArrayList arrayList2 = this.g;
                float f19 = 4.0f;
                if (i8 >= 0 && i8 < arrayList2.size() && id2Var != null && (this.s || this.u)) {
                    float max = Math.max(f17, Math.min(1.0f, id2Var.L1));
                    vm9 vm9Var = (vm9) arrayList2.get(i8);
                    int d = b10.d(4.0f, vm9Var.b.bottom, i5);
                    float f20 = vm9Var.P + vm9Var.Q;
                    if (vm9Var.S) {
                        i4 = d;
                    } else {
                        i4 = i5;
                    }
                    float f21 = f20 - i4;
                    float f22 = vm9Var.N + vm9Var.O;
                    if (!vm9Var.R) {
                        d = i5;
                    }
                    i3 = Math.round(hm.R1(f21, f22 - d, max));
                } else {
                    int i9 = i5;
                    int i10 = i9;
                    while (true) {
                        if (i9 < arrayList2.size()) {
                            vm9 vm9Var2 = (vm9) arrayList2.get(i9);
                            boolean R = vm9Var2.R();
                            Rect rect = vm9Var2.b;
                            if (R) {
                                float f23 = f19;
                                if (id2Var != null && (this.s || this.u)) {
                                    H2 = hm.U1(Math.max(f17, Math.min(1.0f, id2Var.L1)), vm9Var2.Q, vm9Var2.O);
                                } else {
                                    H2 = vm9Var2.H();
                                }
                                int i11 = H2 + i10;
                                if (i9 == i8 && rect.bottom > hm.L(f23)) {
                                    f16 = f23;
                                    i11 = mk9.f(f16, rect.bottom, i11);
                                } else {
                                    f16 = f23;
                                }
                                i10 = i11;
                            } else {
                                f16 = f19;
                            }
                            if (i9 == i8) {
                                i3 = i10;
                                break;
                            }
                            i9++;
                            f19 = f16;
                            f17 = 0.0f;
                        } else {
                            i3 = this.A;
                            break;
                        }
                    }
                }
                int i12 = sm9Var.b;
                ArrayList arrayList3 = this.g;
                float f24 = 1.0f;
                for (int i13 = sm9Var.a; i13 < Math.min(i12 + 1, arrayList3.size()); i13++) {
                    vm9 vm9Var3 = (vm9) arrayList3.get(i13);
                    if (vm9Var3.R()) {
                        f24 *= vm9Var3.y();
                    }
                }
                int L = hm.L(3.0f) * sm9Var.d;
                int i14 = sm9Var.e + L;
                int i15 = L + sm9Var.f;
                if (i3 - r > i14 + i15) {
                    r += i14;
                    i3 -= i15;
                }
                RectF rectF = hm.P;
                rectF.set(sm9Var.c, r, this.C - hm.L(sm9Var.d * 12), i3);
                canvas3.save();
                canvas3.scale(f24, f24, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(rha.U0 / 3.0f);
                this.y.d(canvas3, rectF, floor, floor, floor, 1.0f, false, false);
                this.y.f(canvas3, rectF, 1.0f);
                canvas3.restore();
                size = size;
                i6 = i7;
                f17 = 0.0f;
                i5 = 0;
            }
        }
        int i16 = 0;
        while (i16 < this.g.size()) {
            vm9 vm9Var4 = (vm9) this.g.get(i16);
            if ((vm9Var4 instanceof kn9) && (vm9Var4.R || vm9Var4.S)) {
                kn9 kn9Var = (kn9) vm9Var4;
                int r2 = kn9Var.X.r();
                yn9 yn9Var = kn9Var.Y;
                if (yn9Var != null) {
                    i2 = yn9Var.r();
                } else {
                    i2 = 0;
                }
                int max2 = Math.max(r2, i2);
                if (max2 > 0) {
                    if (id2Var != null && (this.s || this.u)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f11 = Math.max(0.0f, Math.min(f18, id2Var.L1));
                    } else {
                        f11 = f18;
                    }
                    if (z5) {
                        if (kn9Var.S) {
                            f14 = f18;
                        } else {
                            f14 = 0.0f;
                        }
                        if (kn9Var.R) {
                            f15 = f18;
                        } else {
                            f15 = 0.0f;
                        }
                        f12 = hm.R1(f14, f15, f11);
                    } else if (kn9Var.R) {
                        f12 = f18;
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 > 0.0f) {
                        float f25 = ((this.C + this.T) - this.S) / 2.0f;
                        float f26 = max2 / 2.0f;
                        float L2 = (f25 - f26) - hm.L(30.0f);
                        float L3 = f25 + f26 + hm.L(30.0f);
                        if (z5) {
                            f13 = hm.R1(kn9Var.P, kn9Var.N, f11);
                            H = hm.U1(f11, kn9Var.Q, kn9Var.O);
                        } else {
                            f13 = kn9Var.N;
                            H = kn9Var.H();
                        }
                        float L4 = hm.L(8.0f) + f13;
                        float L5 = (f13 + H) - hm.L(8.0f);
                        if (L5 > L4) {
                            RectF rectF2 = hm.P;
                            rectF2.set(L2, L4, L3, L5);
                            float floor2 = (float) Math.floor(rha.U0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, f12, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(2131231971).mutate();
                                this.i = drawable;
                            }
                            drawable.setColorFilter(this.y.h(), PorterDuff.Mode.SRC_IN);
                            this.i.setAlpha((int) (f12 * 255.0f));
                            int intrinsicWidth = this.i.getIntrinsicWidth();
                            int intrinsicHeight = this.i.getIntrinsicHeight();
                            canvas3.save();
                            canvas3.clipRect(L2, L4, L3, L5);
                            int i17 = (int) L2;
                            int i18 = (int) L4;
                            i = i16;
                            this.i.setBounds(hm.L(8.0f) + i17, hm.L(7.0f) + i18, mk9.w(8.0f, i17, intrinsicWidth), mk9.w(7.0f, i18, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(L2, L4, L3, L5);
                            int i19 = (int) L3;
                            int i20 = (int) L5;
                            this.i.setBounds(ow6.x(8.0f, i19, intrinsicWidth), ow6.x(7.0f, i20, intrinsicHeight), i19 - hm.L(8.0f), i20 - hm.L(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(255);
                            i16 = i + 1;
                            f18 = 1.0f;
                        }
                    }
                }
            }
            i = i16;
            i16 = i + 1;
            f18 = 1.0f;
        }
        s67 s67Var = this.b;
        if (!this.O && (s67Var == null || !ye7.t1(this.a).j4.z(s67Var))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && this.U == null) {
            this.V = 0.0f;
        } else {
            mn mnVar = this.U;
            if (mnVar == null) {
                mn mnVar2 = new mn(0L, 350L, r53.h);
                this.U = mnVar2;
                mnVar = mnVar2;
            }
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float e = mnVar.e(false, f3);
            this.V = e;
            if (e > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        }
        if (id2Var != null && (this.s || this.u)) {
            f4 = 1.0f;
            f5 = Math.max(0.0f, Math.min(1.0f, id2Var.L1));
        } else {
            f4 = 1.0f;
            f5 = 1.0f;
        }
        this.t = f5;
        int i21 = (f5 > f4 ? 1 : (f5 == f4 ? 0 : -1));
        if (i21 >= 0) {
            this.s = false;
            this.u = false;
        }
        boolean z6 = this.s;
        if (!z6 && !this.u) {
            z3 = z;
        } else {
            z3 = false;
        }
        if (z6 && f5 < 1.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            ArrayList arrayList4 = this.g;
            for (int i22 = 0; i22 < arrayList4.size(); i22++) {
                vm9 vm9Var5 = (vm9) arrayList4.get(i22);
                if (vm9Var5 instanceof bn9) {
                    bn9 bn9Var2 = (bn9) vm9Var5;
                    bn9Var2.e0 = hm.R1(bn9Var2.P, bn9Var2.N, f5) + bn9Var2.H();
                    int i23 = i22 + 1;
                    while (true) {
                        if (i23 < arrayList4.size()) {
                            vm9 vm9Var6 = (vm9) arrayList4.get(i23);
                            do {
                                vm9Var6 = vm9Var6.M;
                                if (vm9Var6 == null) {
                                    f10 = hm.R1(((vm9) arrayList4.get(i23)).P, ((vm9) arrayList4.get(i23)).N, f5);
                                    break;
                                }
                            } while (vm9Var6 != bn9Var2);
                            i23++;
                        } else {
                            f10 = Float.MAX_VALUE;
                            break;
                        }
                    }
                    bn9Var2.f0 = f10;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i24 = 0; i24 < arrayList5.size(); i24++) {
            vm9 vm9Var7 = (vm9) arrayList5.get(i24);
            if (vm9Var7 instanceof qn9) {
                qn9 qn9Var = (qn9) vm9Var7;
                if (qn9Var.i0) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                if (qn9Var.h0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                qn9Var.j0 = hm.R1(f8, f9, f5);
                qn9Var.k0 = hm.U1(f5, qn9Var.Q, qn9Var.O);
            }
        }
        int i25 = 0;
        while (i25 < this.g.size()) {
            vm9 vm9Var8 = (vm9) this.g.get(i25);
            if (vm9Var8.R || vm9Var8.S) {
                float R12 = hm.R1(vm9Var8.P, vm9Var8.N, f5);
                boolean z7 = vm9Var8 instanceof cn9;
                if (z7) {
                    R1 = 1.0f;
                } else {
                    if (vm9Var8.S) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (vm9Var8.R) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    R1 = hm.R1(f6, f7, f5);
                }
                if (R1 > 0.0f) {
                    int H3 = vm9Var8.H();
                    if (!z3 || (H3 + R12 > f && R12 < f2)) {
                        canvas3.save();
                        if (z4 && (bn9Var = vm9Var8.M) != null && !z7) {
                            float f27 = -3.4028235E38f;
                            float f28 = Float.MAX_VALUE;
                            for (bn9Var = vm9Var8.M; bn9Var != null; bn9Var = bn9Var.M) {
                                f27 = Math.max(f27, bn9Var.e0);
                                f28 = Math.min(f28, bn9Var.f0);
                            }
                            if (f28 <= f27) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f27, this.C + this.T, f28);
                            }
                        }
                        canvas3.translate(0.0f, R12);
                        if (R1 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, H3, (int) (R1 * 255.0f), 31);
                            vm9Var8.s(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            vm9Var8.s(canvas2);
                        }
                        canvas2.restore();
                        i25++;
                        canvas3 = canvas2;
                    }
                }
            }
            canvas2 = canvas3;
            i25++;
            canvas3 = canvas2;
        }
        if (i21 >= 0) {
            W();
        }
    }

    public final void i(Canvas canvas, ColorFilter colorFilter) {
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i < arrayList.size()) {
                    vm9 vm9Var = (vm9) arrayList.get(i);
                    if (vm9Var.R) {
                        canvas.save();
                        canvas.translate(0.0f, vm9Var.N);
                        vm9Var.r(canvas, colorFilter);
                        canvas.restore();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final vm9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int L;
        int i3;
        int i4;
        o3d o3dVar;
        int i5;
        TLRPC.Document s;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        int i7;
        SpannableStringBuilder spannableStringBuilder2;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        rn9 rn9Var;
        int i8;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        zn9 zn9Var;
        int L2;
        vm9 vm9Var;
        boolean z5;
        zn9 zn9Var2 = this;
        int i13 = i2;
        int i14 = rect.left + rect.right;
        int i15 = zn9Var2.B;
        if (i14 >= i15) {
            return null;
        }
        boolean z6 = pageBlock instanceof TL_iv.pageBlockThinking;
        int i16 = 0;
        ArrayList arrayList = zn9Var2.g;
        if (z6) {
            sn9 sn9Var = new sn9(zn9Var2, new Rect(), i15, zn9Var2.l(pageBlock.text, 0));
            arrayList.add(sn9Var);
            return sn9Var;
        } else if (!o.H(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                zn9 zn9Var3 = zn9Var2.P;
                if (zn9Var3 == null) {
                    vm9Var = null;
                } else {
                    ArrayList arrayList2 = zn9Var3.g;
                    int size = arrayList2.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 < size) {
                            Object obj = arrayList2.get(i17);
                            i17++;
                            vm9 vm9Var2 = (vm9) obj;
                            if (jn9.class.isInstance(vm9Var2) && (vm9Var2 instanceof jn9)) {
                                String str = ((jn9) vm9Var2).o0;
                                String w = w(pageBlock.text);
                                if (str != null && str.length() <= w.length() && w.length() > 0) {
                                    z5 = w.startsWith(str);
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    vm9Var = (vm9) jn9.class.cast(vm9Var2);
                                    break;
                                }
                            }
                        } else {
                            vm9Var = null;
                            break;
                        }
                    }
                }
                jn9 jn9Var = new jn9(zn9Var2, rect, zn9Var2.B, pageblockpreformatted, (jn9) vm9Var);
                jn9Var.G = 2131754016;
                arrayList.add(jn9Var);
                return jn9Var;
            }
            boolean z7 = pageBlock instanceof TL_iv.pageBlockList;
            TextPaint textPaint2 = zn9Var2.x;
            if (z7) {
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i18 = i + 1;
                textPaint2.setTextSize(hm.L(rha.S0));
                int L3 = hm.L(16.0f);
                for (int i19 = 0; i19 < pageblocklist.items.size(); i19++) {
                    if (pageblocklist.items.get(i19).checkbox) {
                        L2 = hm.L(26.0f);
                    } else {
                        L2 = hm.L(16.0f);
                    }
                    L3 = Math.max(L3, L2);
                }
                Rect rect2 = new Rect(rect);
                if (zn9Var2.H()) {
                    rect2.right += L3;
                } else {
                    rect2.left += L3;
                }
                int i20 = 0;
                while (i20 < pageblocklist.items.size()) {
                    TL_iv.PageListItem pageListItem = pageblocklist.items.get(i20);
                    if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                        TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                        pn9 pn9Var = new pn9(zn9Var2, new Rect(rect2), i15, zn9Var2.l(tL_pageListItemText.text, i13));
                        pn9Var.n = L3;
                        if (tL_pageListItemText.checkbox) {
                            pn9Var.a0(tL_pageListItemText, tL_pageListItemText.checked);
                        } else {
                            pn9Var.b0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z8 = tL_pageListItemText.checkbox;
                        boolean z9 = tL_pageListItemText.checked;
                        pn9Var.w = i18;
                        pn9Var.x = false;
                        pn9Var.y = z8;
                        pn9Var.E = z9;
                        arrayList.add(pn9Var);
                    } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = (TL_iv.TL_pageListItemBlocks) pageListItem;
                        if (!tL_pageListItemBlocks.blocks.isEmpty()) {
                            int size2 = arrayList.size();
                            int i21 = 0;
                            boolean z10 = false;
                            while (i21 < tL_pageListItemBlocks.blocks.size()) {
                                int i22 = i21;
                                vm9 j = j(tL_pageListItemBlocks.blocks.get(i21), i18, new Rect(rect2), i13, N(i21, tL_pageListItemBlocks.blocks));
                                int i23 = i18;
                                if (j != null && !z10) {
                                    j.n = L3;
                                    if (tL_pageListItemBlocks.checkbox) {
                                        j.a0(tL_pageListItemBlocks, tL_pageListItemBlocks.checked);
                                    } else {
                                        j.b0("•◦▪".charAt(i % 3) + "");
                                    }
                                    boolean z11 = tL_pageListItemBlocks.checkbox;
                                    boolean z12 = tL_pageListItemBlocks.checked;
                                    j.w = i23;
                                    j.x = false;
                                    j.y = z11;
                                    j.E = z12;
                                    z10 = true;
                                }
                                i18 = i23;
                                i21 = i22 + 1;
                                zn9Var2 = this;
                            }
                            i12 = i18;
                            zn9Var = zn9Var2;
                            int size3 = arrayList.size();
                            for (int i24 = size2; i24 < size3; i24++) {
                                vm9 vm9Var3 = (vm9) arrayList.get(i24);
                                if (vm9Var3.w == 0) {
                                    vm9Var3.w = i12;
                                    vm9Var3.x = false;
                                }
                            }
                            i20++;
                            zn9Var2 = zn9Var;
                            i18 = i12;
                        }
                    }
                    i12 = i18;
                    zn9Var = zn9Var2;
                    i20++;
                    zn9Var2 = zn9Var;
                    i18 = i12;
                }
                return null;
            }
            zn9 zn9Var4 = zn9Var2;
            boolean z13 = true;
            if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                int i25 = i + 1;
                textPaint2.setTextSize(hm.L(rha.S0));
                new TextPaint(textPaint2).setTypeface(hm.o());
                int L4 = hm.L(16.0f);
                for (int i26 = 0; i26 < pageblockorderedlist.items.size(); i26++) {
                    TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i26);
                    String M = M(pageblockorderedlist, pageListOrderedItem, i26);
                    if (pageListOrderedItem.checkbox) {
                        i11 = hm.L(26.0f);
                    } else {
                        i11 = 0;
                    }
                    L4 = Math.max(L4, hm.L(8.0f) + ((int) Math.ceil(textPaint.measureText(M))) + i11);
                }
                Rect rect3 = new Rect(rect);
                if (zn9Var4.H()) {
                    rect3.right += L4;
                } else {
                    rect3.left += L4;
                }
                int i27 = 0;
                while (i27 < pageblockorderedlist.items.size()) {
                    TL_iv.PageListOrderedItem pageListOrderedItem2 = pageblockorderedlist.items.get(i27);
                    if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2;
                        pn9 pn9Var2 = new pn9(zn9Var4, new Rect(rect3), i15, zn9Var4.l(tL_pageListOrderedItemText.text, i13));
                        pn9Var2.n = L4;
                        pn9Var2.b0(M(pageblockorderedlist, tL_pageListOrderedItemText, i27));
                        if (tL_pageListOrderedItemText.checkbox) {
                            pn9Var2.a0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                        }
                        boolean z14 = tL_pageListOrderedItemText.checkbox;
                        boolean z15 = tL_pageListOrderedItemText.checked;
                        pn9Var2.w = i25;
                        pn9Var2.x = z13;
                        pn9Var2.y = z14;
                        pn9Var2.E = z15;
                        arrayList.add(pn9Var2);
                    } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2;
                        if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                            int i28 = i16;
                            int i29 = i28;
                            while (i28 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                zn9 zn9Var5 = zn9Var4;
                                int i30 = i25;
                                int i31 = i28;
                                vm9 j2 = zn9Var5.j(tL_pageListOrderedItemBlocks.blocks.get(i28), i30, new Rect(rect3), i13, N(i28, tL_pageListOrderedItemBlocks.blocks));
                                zn9Var4 = zn9Var5;
                                i25 = i30;
                                int i32 = i13;
                                if (j2 != null && i29 == 0) {
                                    j2.n = L4;
                                    if (tL_pageListOrderedItemBlocks.checkbox) {
                                        j2.a0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                    }
                                    j2.b0(M(pageblockorderedlist, tL_pageListOrderedItemBlocks, i27));
                                    if (tL_pageListOrderedItemBlocks.checkbox) {
                                        j2.a0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                    }
                                    boolean z16 = tL_pageListOrderedItemBlocks.checkbox;
                                    boolean z17 = tL_pageListOrderedItemBlocks.checked;
                                    j2.w = i25;
                                    j2.x = true;
                                    j2.y = z16;
                                    j2.E = z17;
                                    i29 = 1;
                                }
                                i28 = i31 + 1;
                                i13 = i32;
                            }
                            i10 = i13;
                            int size4 = arrayList.size();
                            for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                vm9 vm9Var4 = (vm9) arrayList.get(size5);
                                if (vm9Var4.w == 0) {
                                    vm9Var4.w = i25;
                                    vm9Var4.x = true;
                                }
                            }
                            i27++;
                            i13 = i10;
                            z13 = true;
                            i16 = 0;
                        }
                    }
                    i10 = i13;
                    i27++;
                    i13 = i10;
                    z13 = true;
                    i16 = 0;
                }
                return null;
            }
            int i33 = i13;
            boolean z18 = pageBlock instanceof TL_iv.pageBlockBlockquote;
            ArrayList arrayList3 = zn9Var4.h;
            if (z18) {
                int i34 = rect.left;
                int size6 = arrayList.size();
                TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                SpannableStringBuilder l = zn9Var4.l(pageBlock.text, Q(i33, q(pageBlock)));
                TL_iv.RichText richText = pageblockblockquote2.caption;
                if (richText != null && !TextUtils.isEmpty(w(richText))) {
                    spannableStringBuilder2 = zn9Var4.l(pageblockblockquote2.caption, Q(i33, 11));
                } else {
                    spannableStringBuilder2 = null;
                }
                if (pageblockblockquote2.collapsed) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(l);
                    if (spannableStringBuilder2 != null) {
                        spannableStringBuilder3.append('\n');
                        i9 = spannableStringBuilder3.length();
                        spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                    } else {
                        i9 = -1;
                    }
                    int i35 = i9;
                    ?? qn9Var = new qn9(zn9Var4, new Rect(hm.L(12.0f) + rect.left, hm.L(4.0f) + rect.top, hm.L(20.0f) + rect.right, hm.L(4.0f) + rect.bottom), zn9Var4.B, pageblockblockquote2, spannableStringBuilder3);
                    pageblockblockquote = pageblockblockquote2;
                    qn9Var.c0 = i35;
                    qn9Var.i0(hm.L(8.0f), hm.L(8.0f));
                    rn9Var = qn9Var;
                } else {
                    pageblockblockquote = pageblockblockquote2;
                    rn9Var = new rn9(zn9Var4, new Rect(hm.L(12.0f) + rect.left, hm.L(12.0f) + rect.top, hm.L(12.0f) + rect.right, hm.L(14.0f) + rect.bottom), zn9Var4.B, l, spannableStringBuilder2, Layout.Alignment.ALIGN_NORMAL);
                }
                rn9Var.G = 2131753957;
                arrayList.add(rn9Var);
                int size7 = arrayList.size() - 1;
                int L5 = hm.L(8.0f);
                if (pageblockblockquote.collapsed) {
                    i8 = hm.L(8.0f);
                } else {
                    i8 = 0;
                }
                arrayList3.add(new sm9(size6, size7, i34, i, L5, i8));
                return rn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                int i36 = rect.left;
                int i37 = i + 1;
                int size8 = arrayList.size();
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                TL_iv.RichText richText2 = pageblockblockquoteblocks.caption;
                if (richText2 != null && !TextUtils.isEmpty(w(richText2))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i38 = 0;
                while (i38 < pageblockblockquoteblocks.blocks.size()) {
                    if (i38 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i38 == pageblockblockquoteblocks.blocks.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    TL_iv.PageBlock pageBlock2 = pageblockblockquoteblocks.blocks.get(i38);
                    int L6 = hm.L(12.0f) + rect.left;
                    int i39 = rect.top;
                    if (z3) {
                        i6 = hm.L(4.0f);
                    } else {
                        i6 = 0;
                    }
                    int i40 = i39 + i6;
                    int L7 = hm.L(12.0f) + rect.right;
                    int i41 = i37;
                    int i42 = rect.bottom;
                    if (z4 && !z2) {
                        i7 = hm.L(4.0f);
                    } else {
                        i7 = 0;
                    }
                    j(pageBlock2, i41, new Rect(L6, i40, L7, i42 + i7), Q(i33, 9), N(i38, pageblockblockquoteblocks.blocks));
                    i38++;
                    i33 = i33;
                    pageblockblockquoteblocks = pageblockblockquoteblocks;
                    i37 = i41;
                }
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks2 = pageblockblockquoteblocks;
                int i43 = i33;
                if (arrayList.size() > size8) {
                    ((vm9) arrayList.get(size8)).F = 2131753957;
                }
                if (z2) {
                    pn9 pn9Var3 = new pn9(this, new Rect(hm.L(12.0f) + rect.left, rect.top, hm.L(12.0f) + rect.right, hm.L(6.0f) + rect.bottom), i15, new SpannableStringBuilder(l(pageblockblockquoteblocks2.caption, Q(i43, 11))));
                    pn9Var3.c0 = 0;
                    pn9Var3.i0(hm.L(2.0f), 0);
                    arrayList.add(pn9Var3);
                }
                arrayList3.add(new sm9(size8, arrayList.size() - 1, i36, i, 0, 0));
                return null;
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                SpannableStringBuilder l2 = l(pageBlock.text, Q(i33, q(pageBlock)));
                TL_iv.RichText richText3 = pageblockpullquote.caption;
                if (richText3 != null && !TextUtils.isEmpty(w(richText3))) {
                    spannableStringBuilder = l(pageblockpullquote.caption, Q(i33, 11));
                } else {
                    spannableStringBuilder = null;
                }
                rn9 rn9Var2 = new rn9(this, new Rect(hm.L(30.0f) + rect.left, hm.L(16.0f) + rect.top, hm.L(30.0f) + rect.right, hm.L(16.0f) + rect.bottom), this.B, l2, spannableStringBuilder, Layout.Alignment.ALIGN_CENTER);
                rn9Var2.G = 2131753958;
                arrayList.add(rn9Var2);
                return rn9Var2;
            } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                xm9 xm9Var = new xm9(this, rect, i15, (TL_iv.pageBlockButtonRow) pageBlock);
                xm9Var.G = 2131754867;
                arrayList.add(xm9Var);
                return xm9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                try {
                    on9 on9Var = new on9(this, rect, i15, (TL_iv.pageBlockTable) pageBlock);
                    on9Var.G = 2131754850;
                    arrayList.add(on9Var);
                    return on9Var;
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                gn9 gn9Var = new gn9(this, rect, i15, (TL_iv.pageBlockMath) pageBlock);
                arrayList.add(gn9Var);
                return gn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockDivider) {
                dn9 dn9Var = new dn9(this, rect, i15);
                arrayList.add(dn9Var);
                return dn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                in9 in9Var = new in9(this, rect, this.B, pageblockphoto, arrayList.isEmpty());
                arrayList.add(in9Var);
                k(pageblockphoto.caption, rect, i33);
                return in9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                un9 un9Var = new un9(this, rect, this.B, pageblockvideo, arrayList.isEmpty());
                arrayList.add(un9Var);
                k(pageblockvideo.caption, rect, i33);
                return un9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                an9 an9Var = new an9(this, rect, this.B, pageblockcollage, arrayList.isEmpty());
                arrayList.add(an9Var);
                k(pageblockcollage.caption, rect, i33);
                return an9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                mn9 mn9Var = new mn9(this, rect, this.B, pageblockslideshow, arrayList.isEmpty());
                arrayList.add(mn9Var);
                k(pageblockslideshow.caption, rect, i33);
                return mn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                fn9 fn9Var = new fn9(this, rect, i15, pageblockmap);
                arrayList.add(fn9Var);
                k(pageblockmap.caption, rect, i33);
                return fn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                HashMap hashMap = this.m;
                if (((s67) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.out = true;
                    int i44 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                    pageblockaudio.mid = i44;
                    tL_message.id = i44;
                    s67 s67Var = this.b;
                    tL_message.realId = s67Var.L1();
                    tL_message.dialog_id = s67.B0(s67Var.k);
                    TLRPC.Peer peer = s67Var.k.peer_id;
                    tL_message.peer_id = peer;
                    int i45 = this.a;
                    if (peer == null) {
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_message.peer_id = tL_peerUser;
                        tL_peerUser.user_id = aec.h(i45).e();
                    }
                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                    tL_message.from_id = tL_peerUser2;
                    tL_peerUser2.user_id = aec.h(i45).e();
                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                    tL_message.message = "";
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.flags |= 3;
                    tL_messageMediaDocument.document = s;
                    tL_message.flags |= 768;
                    s67 s67Var2 = new s67(i45, tL_message, false, true);
                    this.l.add(s67Var2);
                    hashMap.put(pageblockaudio, s67Var2);
                }
                um9 um9Var = new um9(this, rect, i15, pageblockaudio);
                arrayList.add(um9Var);
                k(pageblockaudio.caption, rect, i33);
                return um9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                en9 en9Var = new en9(this, rect, i15, pageblockdocument);
                arrayList.add(en9Var);
                k(pageblockdocument.caption, rect, i33);
                return en9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                return j(((TL_iv.pageBlockCover) pageBlock).cover, i, rect, i33, false);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockAnchor) {
                    String str2 = ((TL_iv.pageBlockAnchor) pageBlock).name;
                    if (str2 == null) {
                        return null;
                    }
                    this.j.put(str2.toLowerCase(), Integer.valueOf(arrayList.size()));
                    return null;
                }
                if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                    TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
                    AtomicInteger atomicInteger = fp9.t0;
                    if (pageblockembed.html != null && r3d.m(pageblockembed.url)) {
                        if (r3d.m(pageblockembed.url)) {
                            String str3 = pageblockembed.url;
                            int i0 = i15 + (fp9.i0() << 1);
                            if (r3d.m(str3)) {
                                o3dVar = (o3d) r3d.a.get(str3);
                            } else {
                                o3dVar = null;
                            }
                            if (o3dVar != null && (i5 = o3dVar.e) != 0) {
                                i0 = Math.min(i0, hm.L(Math.max(200, i5)));
                            }
                            i15 = i0 - (fp9.i0() << 1);
                        }
                        fp9 fp9Var = new fp9(this, rect, i15, pageblockembed, arrayList.isEmpty());
                        arrayList.add(fp9Var);
                        k(pageblockembed.caption, rect, i33);
                        return fp9Var;
                    }
                }
                if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                    if (nwd.a(i33, 9)) {
                        i4 = hm.L(6.0f);
                    } else if (i > 0) {
                        i4 = hm.L(4.0f);
                    } else {
                        i4 = 0;
                    }
                    tn9 tn9Var = new tn9(this, new Rect((rect.left + i4) - hm.L(7.0f), Math.max(hm.L(14.0f), rect.top), (rect.right + i4) - hm.L(7.0f), Math.max(hm.L(14.0f), rect.bottom)), this.B, arrayList.size(), i);
                    this.e.add(tn9Var);
                    if (i == 0) {
                        this.f.add(tn9Var);
                    }
                    arrayList.add(tn9Var);
                    return tn9Var;
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    bn9 bn9Var = new bn9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i33 & (-17)));
                    arrayList.add(bn9Var);
                    for (int i46 = 0; i46 < pageblockdetails.blocks.size(); i46++) {
                        j(pageblockdetails.blocks.get(i46), i + 1, rect, i33, N(i46, pageblockdetails.blocks));
                    }
                    arrayList.add(new cn9(this, new Rect(rect.left, 0, rect.right, 0), i15));
                    for (int size9 = arrayList.size(); size9 < arrayList.size(); size9++) {
                        vm9 vm9Var5 = (vm9) arrayList.get(size9);
                        if (vm9Var5.M == null) {
                            vm9Var5.M = bn9Var;
                        }
                    }
                    return bn9Var;
                } else {
                    boolean z19 = f21.a;
                    return null;
                }
            }
        } else {
            boolean H = o.H(pageBlock);
            pn9 pn9Var4 = new pn9(zn9Var2, rect, i15, zn9Var2.l(pageBlock.text, Q(i13, q(pageBlock))));
            if (H) {
                pn9Var4.i0(hm.L(10.0f), hm.L(6.0f));
            } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                if (z) {
                    L = 0;
                } else {
                    L = hm.L(6.0f);
                }
                pn9Var4.i0(L, hm.L(6.0f));
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                i3 = 2131753991;
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                i3 = 2131753990;
            } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                i3 = 2131753989;
            } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                i3 = 2131753988;
            } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                i3 = 2131753987;
            } else if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                i3 = 2131753986;
            } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                i3 = 2131753993;
            } else {
                i3 = 0;
            }
            pn9Var4.G = i3;
            arrayList.add(pn9Var4);
            return pn9Var4;
        }
    }

    public final void k(TL_iv.PageCaption pageCaption, Rect rect, int i) {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        if (pageCaption != null) {
            TL_iv.RichText richText = pageCaption.text;
            boolean z2 = false;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                z = true;
            } else {
                z = false;
            }
            TL_iv.RichText richText2 = pageCaption.credit;
            if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty)) {
                z2 = true;
            }
            if (!z && !z2) {
                return;
            }
            int Q = Q(i, 10);
            SpannableStringBuilder spannableStringBuilder2 = null;
            if (z) {
                spannableStringBuilder = l(pageCaption.text, Q);
            } else {
                spannableStringBuilder = null;
            }
            if (z2) {
                spannableStringBuilder2 = l(pageCaption.credit, Q);
            }
            this.g.add(new zm9(this, rect, this.B, spannableStringBuilder, spannableStringBuilder2));
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new wn9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new tm9(richText, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i) {
        CharSequence charSequence;
        Object size;
        int length = spannableStringBuilder.length();
        if (!(richText instanceof TL_iv.textEmpty)) {
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append(((TL_iv.textPlain) richText).text);
            } else {
                if (richText instanceof TL_iv.textDiff) {
                    TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
                    boolean j = ep9.j(textdiff.text);
                    boolean j2 = ep9.j(textdiff.old_text);
                    if (j) {
                        if (!j2) {
                            n(textdiff.old_text, spannableStringBuilder, i, new tpb(y(8192), 0));
                        }
                    } else {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new tpb(y(4096), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new ssa());
                        }
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new wn9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new wn9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new wn9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new wn9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new wn9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new kbc(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    TL_iv.RichText richText3 = richText.text;
                    n(richText3, spannableStringBuilder, i, new kbc("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new wn9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | 4096;
                    n(richText.text, spannableStringBuilder, i9, new wn9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | 8192;
                    n(richText.text, spannableStringBuilder, i10, new wn9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String h = o98.h(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        h = b10.i("+", h);
                    }
                    n(richText.text, spannableStringBuilder, i, new kbc(b10.i("tel:", h), y(1024)));
                } else if (richText instanceof TL_iv.textAnchor) {
                    TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText;
                    String str = textanchor.name;
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        if (!(textanchor.text instanceof TL_iv.textEmpty)) {
                            this.k.put(lowerCase, textanchor);
                        } else {
                            HashMap hashMap = this.j;
                            if (!hashMap.containsKey(lowerCase)) {
                                hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                            }
                        }
                    }
                    TL_iv.RichText richText4 = richText.text;
                    String str2 = textanchor.name;
                    if (str2 != null) {
                        str2.toLowerCase();
                    }
                    n(richText4, spannableStringBuilder, i, new n57((byte) 3));
                } else {
                    int i11 = 4;
                    if (richText instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            n16 a = n16.a(textmath.source, hm.L(this.M + 4), true);
                            if (a != null) {
                                textmath.w = a.b;
                                textmath.h = a.c;
                                textmath.depth = a.d;
                                textmath.bitmap = a.a;
                            }
                        }
                        if (textmath.bitmap != null) {
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append(" ");
                            int length3 = spannableStringBuilder.length();
                            spannableStringBuilder.setSpan(new nob(null, textmath.bitmap, textmath.w, textmath.h, brb.v0(brb.G6, this.D), textmath.depth), length2, length3, 33);
                            String str3 = textmath.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new hpb(textmath.source), length2, length3, 33);
                            }
                        }
                    } else {
                        float f = 1.2f;
                        if (richText instanceof TL_iv.textCustomEmoji) {
                            TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                            if (TextUtils.isEmpty(textcustomemoji.alt)) {
                                charSequence = "😀";
                            } else {
                                charSequence = textcustomemoji.alt;
                            }
                            int length4 = spannableStringBuilder.length();
                            spannableStringBuilder.append(charSequence);
                            int length5 = spannableStringBuilder.length();
                            boolean a2 = nwd.a(i, 13);
                            int i12 = i & 15;
                            if (i12 >= 1 && i12 <= 6) {
                                TextPaint textPaint = new TextPaint(this.w);
                                new wn9(this, i, true).a(textPaint);
                                size = new hn(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                            } else {
                                long j3 = textcustomemoji.document_id;
                                if (a2) {
                                    f = 1.0f;
                                }
                                hn hnVar = new hn(j3, f, (Paint.FontMetricsInt) null);
                                int i13 = this.M + 4;
                                if (a2) {
                                    i11 = -2;
                                }
                                size = hnVar.setSize(hm.L(i13 + i11));
                            }
                            spannableStringBuilder.setSpan(size, length4, length5, 33);
                        } else if (richText instanceof TL_iv.textSpoiler) {
                            n(richText.text, spannableStringBuilder, i, new tpb(y(256), 0));
                        } else if (richText instanceof TL_iv.textMention) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            ?? obj = new Object();
                            obj.d = tL_messageEntityMention;
                            n(richText.text, spannableStringBuilder, i, new ibc(w(richText), (spb) obj));
                        } else if (richText instanceof TL_iv.textHashtag) {
                            TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                            ?? obj2 = new Object();
                            obj2.d = tL_messageEntityHashtag;
                            n(richText.text, spannableStringBuilder, i, new ibc(w(richText), (spb) obj2));
                        } else if (richText instanceof TL_iv.textBotCommand) {
                            n(richText.text, spannableStringBuilder, i, new fbc(w(richText), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textCashtag) {
                            TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                            ?? obj3 = new Object();
                            obj3.d = tL_messageEntityCashtag;
                            n(richText.text, spannableStringBuilder, i, new ibc(w(richText), (spb) obj3));
                        } else if (richText instanceof TL_iv.textAutoUrl) {
                            n(richText.text, spannableStringBuilder, i, new kbc(w(richText), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoEmail) {
                            n(richText.text, spannableStringBuilder, i, new kbc("mailto:".concat(w(richText)), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoPhone) {
                            String w = w(richText);
                            String h2 = o98.h(w, false);
                            if (w.startsWith("+")) {
                                h2 = b10.i("+", h2);
                            }
                            n(richText.text, spannableStringBuilder, i, new kbc(b10.i("tel:", h2), y(1024)));
                        } else if (richText instanceof TL_iv.textTonAddress) {
                            n(richText.text, spannableStringBuilder, i, new ibc("tonaddress:".concat(w(richText)), (spb) null));
                        } else if (richText instanceof TL_iv.textBankCard) {
                            n(richText.text, spannableStringBuilder, i, new ibc("card:".concat(w(richText)), (spb) null));
                        } else if (richText instanceof TL_iv.textMentionName) {
                            n(richText.text, spannableStringBuilder, i, new lbc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textDate) {
                            TL_iv.textDate textdate = (TL_iv.textDate) richText;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.relative = textdate.relative;
                            tL_messageEntityFormattedDate.short_time = textdate.short_time;
                            tL_messageEntityFormattedDate.long_time = textdate.long_time;
                            tL_messageEntityFormattedDate.short_date = textdate.short_date;
                            tL_messageEntityFormattedDate.long_date = textdate.long_date;
                            tL_messageEntityFormattedDate.day_of_week = textdate.day_of_week;
                            tL_messageEntityFormattedDate.date = textdate.date;
                            int i14 = i | 512;
                            TL_iv.RichText richText5 = richText.text;
                            wn9 wn9Var = new wn9(this, i14, false);
                            qp4 qp4Var = new qp4(w(richText), null, tL_messageEntityFormattedDate);
                            int length6 = spannableStringBuilder.length();
                            m(richText5, spannableStringBuilder, i14);
                            if (spannableStringBuilder.length() > length6) {
                                T(wn9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                                T(qp4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            }
                        } else if (richText instanceof TL_iv.textButton) {
                            int length7 = spannableStringBuilder.length();
                            spannableStringBuilder.append("*");
                            ym9 ym9Var = new ym9(this, this.B, (TL_iv.textButton) richText, null);
                            ym9Var.d = 1.2f;
                            spannableStringBuilder.setSpan(ym9Var, length7, spannableStringBuilder.length(), 33);
                        }
                    }
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap != null && richText != null) {
            identityHashMap.put(richText, new int[]{length, spannableStringBuilder.length()});
        }
    }

    public final void n(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(richText, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(TL_iv.RichText richText, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(richText, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((vm9) arrayList.get(i)).o(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((xk7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, id2 id2Var) {
        int H;
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && id2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, id2Var.L1));
            vm9 vm9Var = (vm9) arrayList.get(i);
            return Math.round(hm.R1(vm9Var.P, vm9Var.N, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            vm9 vm9Var2 = (vm9) arrayList.get(i3);
            boolean R = vm9Var2.R();
            if (i3 == i) {
                return i2;
            }
            if (R) {
                if (id2Var != null && (this.s || this.u)) {
                    H = hm.U1(Math.max(0.0f, Math.min(1.0f, id2Var.L1)), vm9Var2.Q, vm9Var2.O);
                } else {
                    H = vm9Var2.H();
                }
                i2 = H + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = richMessage.documents;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Document document = arrayList.get(i);
            i++;
            TLRPC.Document document2 = document;
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public final int t() {
        int i;
        if (this.d && this.A > hm.L(900.0f)) {
            return hm.L(950.0f);
        }
        int i2 = this.A;
        if (this.d) {
            i = hm.L(50.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final TLRPC.Photo u(long j) {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = richMessage.photos;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Photo photo = arrayList.get(i);
            i++;
            TLRPC.Photo photo2 = photo;
            if (photo2.id == j) {
                return photo2;
            }
        }
        return null;
    }

    public final java.lang.String v(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn9.v(int, int):java.lang.String");
    }

    public zn9(s67 s67Var, int i, zn9 zn9Var) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        this.w = new TextPaint(1);
        this.x = new TextPaint(1);
        this.y = new td9(null);
        this.z = new wn3((byte) 8);
        this.K = new RectF();
        this.b = s67Var;
        this.B = i;
        this.a = s67Var.K1;
        I(zn9Var);
    }
}
