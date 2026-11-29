package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class x79 extends LinearLayout {
    public final ArrayList a;
    public final v79 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final n86 e;

    public x79(Context context) {
        super(context);
        this.a = new ArrayList();
        setOrientation(1);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, dve.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xt8 xt8Var = new xt8(context, (byte) 2);
        ImageView imageView = new ImageView(xt8Var.getContext());
        imageView.setImageResource(2131232062);
        asb.s(imageView, brb.E6, null, PorterDuff.Mode.SRC_ATOP);
        xt8Var.addView(imageView);
        frameLayout.addView(xt8Var, dve.e(24, 24, 17));
        v79 v79Var = new v79(context);
        this.b = v79Var;
        v79Var.setLayerType(2, null);
        frameLayout.addView(v79Var, dve.e(70, 70, 17));
        addView(frameLayout, dve.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131753282, null));
        textView.setTextSize(1, 20.0f);
        asb.X(textView, brb.G6, null);
        addView(textView, dve.t(-2, -2, 1, 0, 15, 0, 7));
        n86 n86Var = new n86(getContext(), null);
        this.e = n86Var;
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(1);
        asb.X(n86Var, brb.j5, null);
        n86Var.setLineSpacing(n86Var.getLineSpacingExtra(), n86Var.getLineSpacingMultiplier() * 1.1f);
        addView(n86Var, dve.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        v79 v79Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(ye7.t1(aec.t0).N0(Long.valueOf(-fh3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        r53 r53Var = r53.f;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (true) {
            arrayList2 = this.a;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i3);
            i3++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
            if (!arrayList2.contains(chat2)) {
                arrayList5.add(chat2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
            if (!arrayList3.contains(chat3)) {
                arrayList4.add(chat3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        while (true) {
            frameLayout = this.d;
            if (i5 >= frameLayout.getChildCount()) {
                break;
            }
            v79 v79Var2 = (v79) frameLayout.getChildAt(i5);
            if (v79Var2.getTag() == null) {
                arrayList6.add(v79Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            v79 v79Var3 = new v79(getContext());
            v79Var3.setLayerType(2, null);
            v79Var3.d = chat4;
            rc0 rc0Var = v79Var3.e;
            rc0Var.p(chat4);
            v79Var3.a.g(chat4, rc0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(v79Var3, i, dve.e(70, 70, 17));
            v79Var3.setTranslationX(hm.L(23.0f) * (-size5));
            v79Var3.setAlpha(0.0f);
            v79Var3.setScaleX(0.1f);
            v79Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            v79Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(r53Var).setDuration(200L).start();
            if (size5 == 0) {
                kw kwVar = v79Var3.b;
                kwVar.setScaleY(1.0f);
                kwVar.setScaleX(1.0f);
                kwVar.setAlpha(1.0f);
            }
            arrayList5 = arrayList7;
            i = 0;
        }
        ArrayList arrayList8 = arrayList5;
        int size6 = arrayList4.size();
        int i7 = 0;
        while (true) {
            int i8 = 1;
            if (i7 >= size6) {
                break;
            }
            Object obj5 = arrayList4.get(i7);
            i7++;
            TLRPC.Chat chat5 = (TLRPC.Chat) obj5;
            int size7 = arrayList6.size();
            int i9 = 0;
            while (true) {
                if (i9 < size7) {
                    Object obj6 = arrayList6.get(i9);
                    i9++;
                    v79Var = (v79) obj6;
                    if (v79Var.d == chat5) {
                        break;
                    }
                } else {
                    v79Var = null;
                    break;
                }
            }
            if (v79Var != null) {
                v79Var.setTag("REMOVED");
                v79Var.animate().alpha(0.0f).translationXBy(hm.L(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(r53Var).setDuration(200L).setListener(new w79(this, v79Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    v79 v79Var4 = (v79) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (v79Var4 != v79Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        v79Var4.animate().translationX((-(size9 - i10)) * hm.L(23.0f)).setInterpolator(r53Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (b10.g(i8, arrayList6) == v79Var && arrayList6.size() > i8) {
                    ((v79) b10.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((v79) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((v79) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(r53Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        v79 v79Var5 = this.b;
        if (v79Var5.d == null) {
            v79Var5.d = chat;
            rc0 rc0Var2 = v79Var5.e;
            rc0Var2.p(chat);
            v79Var5.a.g(chat, rc0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(r53Var).translationX(hm.L(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(r53Var).translationX(0.0f).setDuration(200L).start();
        }
        v79Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(r53Var).translationX(0.0f).setDuration(200L).start();
            v79Var5.animate().setInterpolator(r53Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(r53Var).translationX(-hm.L(48.0f)).setDuration(200L).start();
        v79Var5.animate().setInterpolator(r53Var).translationX(hm.L(48.0f)).setDuration(200L).start();
    }
}
