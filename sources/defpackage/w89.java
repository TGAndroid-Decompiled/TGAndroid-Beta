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
public final class w89 extends LinearLayout {
    public final ArrayList a;
    public final u89 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final v86 e;

    public w89(Context context) {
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
        frameLayout.addView(frameLayout2, rwe.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xu8 xu8Var = new xu8(context, (byte) 2);
        ImageView imageView = new ImageView(xu8Var.getContext());
        imageView.setImageResource(2131232064);
        vsb.s(imageView, xrb.E6, null, PorterDuff.Mode.SRC_ATOP);
        xu8Var.addView(imageView);
        frameLayout.addView(xu8Var, rwe.e(24, 24, 17));
        u89 u89Var = new u89(context);
        this.b = u89Var;
        u89Var.setLayerType(2, null);
        frameLayout.addView(u89Var, rwe.e(70, 70, 17));
        addView(frameLayout, rwe.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(2131753306, null));
        textView.setTextSize(1, 20.0f);
        vsb.X(textView, xrb.G6, null);
        addView(textView, rwe.t(-2, -2, 1, 0, 15, 0, 7));
        v86 v86Var = new v86(getContext(), null);
        this.e = v86Var;
        v86Var.setTextSize(1, 14.0f);
        v86Var.setGravity(1);
        vsb.X(v86Var, xrb.j5, null);
        v86Var.setLineSpacing(v86Var.getLineSpacingExtra(), v86Var.getLineSpacingMultiplier() * 1.1f);
        addView(v86Var, rwe.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        u89 u89Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(ef7.s1(wec.t0).M0(Long.valueOf(-ig3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        v43 v43Var = v43.f;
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
            u89 u89Var2 = (u89) frameLayout.getChildAt(i5);
            if (u89Var2.getTag() == null) {
                arrayList6.add(u89Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            u89 u89Var3 = new u89(getContext());
            u89Var3.setLayerType(2, null);
            u89Var3.d = chat4;
            rb0 rb0Var = u89Var3.e;
            rb0Var.p(chat4);
            u89Var3.a.g(chat4, rb0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(u89Var3, i, rwe.e(70, 70, 17));
            u89Var3.setTranslationX(hl.M(23.0f) * (-size5));
            u89Var3.setAlpha(0.0f);
            u89Var3.setScaleX(0.1f);
            u89Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            u89Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(v43Var).setDuration(200L).start();
            if (size5 == 0) {
                kv kvVar = u89Var3.b;
                kvVar.setScaleY(1.0f);
                kvVar.setScaleX(1.0f);
                kvVar.setAlpha(1.0f);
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
                    u89Var = (u89) obj6;
                    if (u89Var.d == chat5) {
                        break;
                    }
                } else {
                    u89Var = null;
                    break;
                }
            }
            if (u89Var != null) {
                u89Var.setTag("REMOVED");
                u89Var.animate().alpha(0.0f).translationXBy(hl.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(v43Var).setDuration(200L).setListener(new v89(this, u89Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    u89 u89Var4 = (u89) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (u89Var4 != u89Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        u89Var4.animate().translationX((-(size9 - i10)) * hl.M(23.0f)).setInterpolator(v43Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (b00.g(i8, arrayList6) == u89Var && arrayList6.size() > i8) {
                    ((u89) b00.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((u89) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((u89) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(v43Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        u89 u89Var5 = this.b;
        if (u89Var5.d == null) {
            u89Var5.d = chat;
            rb0 rb0Var2 = u89Var5.e;
            rb0Var2.p(chat);
            u89Var5.a.g(chat, rb0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(v43Var).translationX(hl.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(v43Var).translationX(0.0f).setDuration(200L).start();
        }
        u89Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(v43Var).translationX(0.0f).setDuration(200L).start();
            u89Var5.animate().setInterpolator(v43Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(v43Var).translationX(-hl.M(48.0f)).setDuration(200L).start();
        u89Var5.animate().setInterpolator(v43Var).translationX(hl.M(48.0f)).setDuration(200L).start();
    }
}
