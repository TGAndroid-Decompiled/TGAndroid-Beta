package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class z8c extends FrameLayout implements zu7 {
    public static final int r0 = 0;
    public final FrameLayout E;
    public final View F;
    public final View G;
    public int H;
    public int I;
    public int J;
    public ValueAnimator K;
    public long L;
    public String M;
    public final ArrayList N;
    public int O;
    public o8c P;
    public e7c Q;
    public boolean R;
    public final dxb S;
    public final wy0 T;
    public final ArrayList U;
    public long V;
    public Boolean W;
    public final int a;
    public float a0;
    public final long b;
    public ValueAnimator b0;
    public final boolean c;
    public boolean c0;
    public final boolean d;
    public float d0;
    public final iwb e;
    public float e0;
    public final nt1 f;
    public boolean f0;
    public boolean g0;
    public final mz8 h;
    public float h0;
    public VelocityTracker i0;
    public boolean j0;
    public ValueAnimator k0;
    public final TextPaint l0;
    public final HashMap m0;
    public final ImageView n;
    public final TextPaint n0;
    public final TextPaint o0;
    public final TextPaint p0;
    public final TextPaint q0;
    public final hf9 r;
    public final u8c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public z8c(Activity activity, int i, long j, iwb iwbVar, final nt1 nt1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        TLRPC.Chat chat;
        TLRPC.User user;
        this.x = new Paint();
        this.H = -1;
        this.J = bm.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(bm.M(16.0f));
        textPaint2.setTypeface(bm.o());
        textPaint3.setTextSize(bm.M(13.0f));
        textPaint4.setTextSize(bm.M(15.0f));
        op9.p(textPaint5, bm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = iwbVar;
        this.f = nt1Var;
        TLRPC.Chat M02 = xi7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = we2.p0(M02);
        this.c = p0;
        if (j == njc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        mz8 mz8Var = new mz8(activity, (byte) 19);
        this.h = mz8Var;
        mz8Var.setElevation(bm.M(9.0f));
        mz8Var.setOutlineProvider(new sj((byte) 19));
        mz8Var.setClipToOutline(true);
        mz8Var.setOnTouchListener(new kzb((byte) 2));
        addView(mz8Var, k1f.e(288, -1, 53));
        int i3 = bm.m;
        xi7 s1 = xi7.s1(i);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(bm.M(20.0f));
        zc0 zc0Var = new zc0((iwb) null);
        if (z) {
            zc0Var.f(1);
            zc0Var.p = 0.75f;
            lf0Var.setImageDrawable(zc0Var);
            String M03 = kh6.M0(2131745565, null);
            i2 = i3;
            M0 = kh6.G(s1.F1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M03;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (M02 != null) {
                    chat = s1.M0(Long.valueOf(M02.linked_monoforum_id));
                } else {
                    chat = null;
                }
                chat = chat == null ? M02 : chat;
                if (chat == null) {
                    str = "";
                } else {
                    zc0Var.p(chat);
                    lf0Var.g(chat, zc0Var);
                    str = chat.title;
                }
                M0 = kh6.M0(2131743571, null);
            } else if (M02 != null) {
                zc0Var.p(M02);
                lf0Var.g(M02, zc0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = kh6.H(',', "Members", i4);
                } else {
                    M0 = kh6.M0(2131743584, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    zc0Var.q(X1);
                    lf0Var.g(X1, zc0Var);
                    str = bkc.r(X1);
                }
                M0 = kh6.M0(2131743584, null);
            }
        }
        rcb rcbVar = new rcb(activity);
        int i5 = nwb.G6;
        boolean z4 = z2;
        boolean z5 = z3;
        rcbVar.setBackground(nwb.Y(nwb.r1(0.06f, nwb.w0(i5, iwbVar)), 24, 24));
        rcbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                nt1 nt1Var2 = nt1Var;
                switch (b) {
                    case 0:
                        kw1 kw1Var = nt1Var2.a;
                        kw1Var.n0.d();
                        if (kw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", kw1Var.getUserConfig().e());
                            kw1Var.presentFragment(new as6(bundle, null));
                            return;
                        }
                        boolean p02 = we2.p0(kw1Var.e);
                        TLRPC.Chat chat2 = kw1Var.e;
                        if (p02) {
                            kw1Var.presentFragment(ProfileActivity.a3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            kw1Var.presentFragment(ProfileActivity.a3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = kw1Var.f;
                            if (user2 != null) {
                                kw1Var.presentFragment(ProfileActivity.a3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        kw1 kw1Var2 = nt1Var2.a;
                        t7 t7Var = kw1Var2.j0;
                        if (t7Var != null && kw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.X();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = kw1Var2.j0.getPopupLayout();
                            wz5 L = wz5.L(kw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        if (c8Var.getIconResId() == 0) {
                                            drawable = c8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) {
                                            drawable2 = new ia9(2131623944, bm.M(24.0f), bm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = kw1Var2.t1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (kw1Var2.getMessagesController().p2(kw1Var2.l6, kw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new so1(kw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new hk1(kw1Var2, L, (byte) 10), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, nwb.F8, nwb.E8, new hn1(kw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof ia9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof la9) {
                                                        la9 la9Var = (la9) c8Var2.getImageView();
                                                        la9Var.setAnimation((ia9) drawable3);
                                                        la9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, nwb.F8, nwb.E8, new wj1(c8Var, (byte) 3));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        mz8Var.addView(rcbVar, k1f.f(48.0f, -1, 51, bm.M(6.0f), i2 - bm.M(1.0f), bm.M(52.0f), 0));
        rcbVar.addView(lf0Var, k1f.f(40.0f, 40, 51, bm.M(6.0f), bm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        int w0 = nwb.w0(i5, iwbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(w0, mode));
        imageView.setBackground(nwb.f0(nwb.r1(0.06f, nwb.w0(i5, iwbVar)), 1, -1));
        imageView.setContentDescription(kh6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                nt1 nt1Var2 = nt1Var;
                switch (b) {
                    case 0:
                        kw1 kw1Var = nt1Var2.a;
                        kw1Var.n0.d();
                        if (kw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", kw1Var.getUserConfig().e());
                            kw1Var.presentFragment(new as6(bundle, null));
                            return;
                        }
                        boolean p02 = we2.p0(kw1Var.e);
                        TLRPC.Chat chat2 = kw1Var.e;
                        if (p02) {
                            kw1Var.presentFragment(ProfileActivity.a3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            kw1Var.presentFragment(ProfileActivity.a3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = kw1Var.f;
                            if (user2 != null) {
                                kw1Var.presentFragment(ProfileActivity.a3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        kw1 kw1Var2 = nt1Var2.a;
                        t7 t7Var = kw1Var2.j0;
                        if (t7Var != null && kw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.X();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = kw1Var2.j0.getPopupLayout();
                            wz5 L = wz5.L(kw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        if (c8Var.getIconResId() == 0) {
                                            drawable = c8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) {
                                            drawable2 = new ia9(2131623944, bm.M(24.0f), bm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = kw1Var2.t1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (kw1Var2.getMessagesController().p2(kw1Var2.l6, kw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new so1(kw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new hk1(kw1Var2, L, (byte) 10), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, nwb.F8, nwb.E8, new hn1(kw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof ia9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof la9) {
                                                        la9 la9Var = (la9) c8Var2.getImageView();
                                                        la9Var.setAnimation((ia9) drawable3);
                                                        la9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, nwb.F8, nwb.E8, new wj1(c8Var, (byte) 3));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        mz8Var.addView(imageView, k1f.f(40.0f, 40, 53, 0, bm.M(3.0f) + i2, bm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(nwb.w0(i5, iwbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        rcbVar.addView(textView, k1f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(7.0f), bm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = nwb.y6;
        textView2.setTextColor(nwb.w0(i6, iwbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        rcbVar.addView(textView2, k1f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(26.0f), bm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new s8c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232512);
        imageView2.setColorFilter(new PorterDuffColorFilter(nwb.w0(i6, iwbVar), mode));
        frameLayout.addView(imageView2, k1f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(kh6.M0(2131745500, null));
        editText.setHintTextColor(nwb.w0(i6, iwbVar));
        editText.setTextColor(nwb.w0(i5, iwbVar));
        editText.addTextChangedListener(new sl6(this, (byte) 22));
        frameLayout.addView(editText, k1f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        mz8Var.addView(frameLayout, k1f.f(48.0f, -1, 51, bm.M(12.0f) - M, (bm.M(56.0f) + i2) - M, bm.M(8.0f) - M, 0));
        hf9 hf9Var = new hf9(activity, iwbVar);
        this.r = hf9Var;
        hf9Var.setLayoutManager(new ra6());
        hf9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f));
        hf9Var.setClipToPadding(false);
        hf9Var.setVerticalScrollBarEnabled(false);
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        t63 t63Var = t63.h;
        je3Var.i = t63Var;
        je3Var.n(350L);
        je3Var.d = (short) 160;
        hf9Var.setItemAnimator(je3Var);
        hf9Var.setSelectorRadius(bm.M(16.0f));
        hf9Var.setSelectorDrawableColor(nwb.r1(0.06f, nwb.w0(i5, iwbVar)));
        u8c u8cVar = new u8c(this);
        this.s = u8cVar;
        hf9Var.setAdapter(u8cVar);
        hf9Var.setOnItemClickListener(new l0(this, nt1Var, (byte) 22));
        hf9Var.setOnItemLongClickListener((xe9) new v7a(this, nt1Var, (byte) 16));
        hf9Var.j(new t8c(this, i, j));
        mz8Var.addView(hf9Var, k1f.f(-1.0f, -1, 119, bm.M(8.0f), bm.M(100.0f) + i2, bm.M(8.0f), 0));
        dxb dxbVar = new dxb(activity, iwbVar, (byte) 13);
        this.S = dxbVar;
        dxbVar.setLayoutManager(new ra6(0, false));
        dxbVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        dxbVar.setClipToPadding(false);
        dxbVar.setHorizontalScrollBarEnabled(false);
        dxbVar.setOverScrollMode(2);
        je3 je3Var2 = new je3();
        je3Var2.m = false;
        je3Var2.C = false;
        je3Var2.o(t63Var);
        je3Var2.n(320L);
        dxbVar.setItemAnimator(je3Var2);
        wy0 wy0Var = new wy0(this, (byte) 12);
        this.T = wy0Var;
        dxbVar.setAdapter(wy0Var);
        dxbVar.setOnItemClickListener(new lb9(this, (byte) 27));
        dxbVar.setVisibility(8);
        mz8Var.addView(dxbVar, k1f.f(36.0f, -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        int i7 = nwb.d6;
        int w02 = nwb.w0(i7, iwbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w02, vo2.o(w02, 0)}));
        mz8Var.addView(view, k1f.f(bm.M(16.0f), -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{w02, vo2.o(w02, 0)}));
        mz8Var.addView(view2, k1f.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = xi7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && we2.w(15, M02)) || bkc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(bm.M(25.0f));
            gradientDrawable.setColor(vo2.o(w02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(bm.M(2.0f));
            frameLayout2.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(bm.o());
            int i8 = nwb.Hi;
            textView3.setTextColor(nwb.w0(i8, iwbVar));
            textView3.setText(kh6.M0(2131747986, null));
            textView3.setGravity(17);
            textView3.setPadding(bm.M(20.0f), 0, bm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(bm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(i8, iwbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(nwb.b0(bm.M(22.0f), nwb.w0(nwb.Di, iwbVar)));
            w7f.a(textView3);
            textView3.setOnClickListener(new ahb(this, nt1Var, (byte) 7));
            frameLayout2.addView(textView3, k1f.c(44.0f, -2));
            mz8Var.addView(frameLayout2, k1f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        mz8Var.setBackgroundColor(nwb.w0(i7, iwbVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.J + this.I;
    }

    private void setTagsShown(boolean z) {
        float f;
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.b0 = ofFloat;
        ofFloat.addUpdateListener(new m8c(this, (byte) 1));
        this.b0.addListener(new r8c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(t63.h);
        this.b0.start();
    }

    public final void a(float f, float f2) {
        long j;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new m8c(this, (byte) 2));
        this.K.addListener(new r8c(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > bm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(t63.h);
        this.K.start();
    }

    public final void b(float f) {
        dxb dxbVar = this.S;
        int childCount = dxbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = dxbVar.getChildAt(i);
            float U1 = bm.U1(0.6f, 1.0f, f);
            childAt.setScaleX(U1);
            childAt.setScaleY(U1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        o8c o8cVar = this.P;
        if (o8cVar != null) {
            bm.r(o8cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        bm.w1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == dv7.j3) {
            if (this.d) {
                n();
            }
        } else if (i == dv7.n4) {
            bm.e0(this.r, new jn0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int r1 = nwb.r1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(r1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        nt1 nt1Var = this.f;
        if (nt1Var != null && this.y > 0.0f) {
            nt1Var.a.A6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        int i = 0;
        this.c0 = false;
        if (this.y <= 0.0f) {
            i = 8;
        }
        setVisibility(i);
        return dispatchTouchEvent;
    }

    public final TLObject e(v8c v8cVar) {
        long n;
        xi7 s1 = xi7.s1(this.a);
        j1a j1aVar = v8cVar.b;
        if (j1aVar != null) {
            n = j1aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = v8cVar.a;
            if (tL_forumTopic != null && this.c) {
                n = gi3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return s1.X1(Long.valueOf(n));
        }
        return s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        xi7 s1 = xi7.s1(i);
        if (j == njc.h(i).e()) {
            return kh6.M0(2131748038, null);
        }
        if (j == 2666000) {
            return kh6.M0(2131754237, null);
        }
        if (j >= 0) {
            return bkc.r(s1.X1(Long.valueOf(j)));
        }
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        if (M0 != null) {
            return M0.title;
        }
        return "";
    }

    public final boolean g() {
        if (!this.d && !this.c && this.b < 0) {
            return true;
        }
        return false;
    }

    public int getContentWidth() {
        return this.J;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        if (this.V == 0 && this.W == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (!this.d && !this.c) {
            if (!TextUtils.isEmpty(this.M) || h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        if (this.P == null && this.O == 0 && !this.R && i()) {
            String str = this.M;
            long j = this.V;
            Boolean bool = this.W;
            f7c f7cVar = xi7.s1(this.a).j4;
            long j2 = -this.b;
            e7c e7cVar = this.Q;
            p8c p8cVar = new p8c(this, str, j, bool);
            f7cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = f7cVar.getMessagesController().j1(-j2);
            Long l = null;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            if (j != 0) {
                l = Long.valueOf(j);
            }
            tL_messages_getForumTopics.icon_emoji_id = l;
            tL_messages_getForumTopics.closed = bool;
            if (e7cVar != null) {
                tL_messages_getForumTopics.offset_date = e7cVar.a;
                tL_messages_getForumTopics.offset_id = e7cVar.b;
                tL_messages_getForumTopics.offset_topic = e7cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = f7cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new pe7(f7cVar, j2, p8cVar, (byte) 19));
        }
    }

    public final boolean k(v8c v8cVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = v8cVar.a;
            if (tL_forumTopic != null) {
                long j = this.V;
                if (j == 0 || tL_forumTopic.icon_emoji_id == j) {
                    Boolean bool = this.W;
                    if (bool != null && tL_forumTopic.closed != bool.booleanValue()) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void l(boolean z) {
        long j;
        c();
        this.N.clear();
        this.Q = null;
        this.R = false;
        if (!i()) {
            return;
        }
        o8c o8cVar = new o8c(this, (byte) 0);
        this.P = o8cVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        bm.g3(o8cVar, j);
    }

    public final boolean m(v8c v8cVar) {
        String str;
        j1a j1aVar = v8cVar.b;
        String str2 = "";
        if (j1aVar != null) {
            String f = f(j1aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(v8cVar);
            if (e instanceof TLRPC.User) {
                str2 = bkc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = v8cVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.M);
    }

    public final void n() {
        boolean z;
        float f;
        boolean z2;
        ArrayList l;
        boolean z3;
        String str;
        String str2;
        String str3;
        float f2;
        ArrayList arrayList;
        boolean z4;
        int visibility = getVisibility();
        u8c u8cVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && u8cVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = u8cVar.c;
        String str4 = u8cVar.d;
        z8c z8cVar = u8cVar.e;
        long j = z8cVar.b;
        int i = z8cVar.a;
        String str5 = z8cVar.M;
        boolean z5 = z8cVar.d;
        if (TextUtils.equals(str4, str5) && z8cVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        u8cVar.d = z8cVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = xi7.s1(i).j4.l(-j);
        }
        if (!z5) {
            wy0 wy0Var = z8cVar.T;
            ArrayList arrayList4 = z8cVar.U;
            if (z8cVar.g()) {
                f2 = f;
                arrayList = (ArrayList) xi7.s1(i).j4.f.f(-j);
            } else {
                f2 = f;
                arrayList = null;
            }
            ArrayList arrayList5 = new ArrayList();
            z3 = z5;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    long longValue = ((Long) obj).longValue();
                    if (longValue != 0) {
                        ArrayList arrayList6 = arrayList;
                        ?? obj2 = new Object();
                        obj2.a = longValue;
                        arrayList5.add(obj2);
                        arrayList = arrayList6;
                    }
                }
            }
            if (z8cVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && z8cVar.h()) {
                z8cVar.V = 0L;
                str = null;
                z8cVar.W = null;
                z8cVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && z8cVar.a0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                x58.a(maVar, true).c(wy0Var);
            } else {
                z4 = true;
                wy0Var.f();
            }
            z8cVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(z8cVar.M) && !z8cVar.h()) {
            arrayList2.add(new v8c(z8cVar));
        }
        if (z3) {
            ArrayList arrayList8 = xi7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                v8c v8cVar = new v8c(z8cVar);
                v8cVar.b = (j1a) obj4;
                if (!TextUtils.isEmpty(z8cVar.M) && !z8cVar.m(v8cVar)) {
                    TLObject e = z8cVar.e(v8cVar);
                    if (e instanceof TLRPC.User) {
                        str3 = bkc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = we2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(z8cVar.M)) {
                    }
                }
                arrayList2.add(v8cVar);
            }
            u8cVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    v8c v8cVar2 = new v8c(z8cVar);
                    v8cVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(z8cVar.M) && !z8cVar.m(v8cVar2)) {
                        TLObject e2 = z8cVar.e(v8cVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = bkc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = we2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(z8cVar.M)) {
                        }
                    }
                    if (z8cVar.k(v8cVar2)) {
                        arrayList2.add(v8cVar2);
                        hashSet.add(Long.valueOf(v8cVar2.a()));
                    }
                }
            }
            if (z8cVar.i()) {
                ArrayList arrayList9 = z8cVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    v8c v8cVar3 = new v8c(z8cVar);
                    v8cVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (z8cVar.k(v8cVar3) && hashSet.add(Long.valueOf(v8cVar3.a()))) {
                        arrayList2.add(v8cVar3);
                    }
                }
            }
            u8cVar.E(arrayList3, z7);
        }
        this.r.post(new o8c(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            hf9 hf9Var = this.r;
            view2.setAlpha(Utilities.i(hf9Var.computeVerticalScrollOffset() / bm.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((hf9Var.computeVerticalScrollRange() - hf9Var.computeVerticalScrollOffset()) - hf9Var.computeVerticalScrollExtent()) / bm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        dv7.f(i).a(this, dv7.v5);
        dv7.f(i).a(this, 2);
        dv7.f(i).a(this, dv7.j3);
        dv7.e().a(this, dv7.n4);
        if (g()) {
            f7c f7cVar = xi7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = f7cVar.n;
            long j2 = -j;
            if (!f7cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - f7cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = f7cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                f7cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new fx2(f7cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        dv7.f(i).n(this, dv7.v5);
        dv7.f(i).n(this, 2);
        dv7.f(i).n(this, dv7.j3);
        dv7.e().n(this, dv7.n4);
        c();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.g0 = true;
            this.h0 = this.y;
            VelocityTracker velocityTracker = this.i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.i0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.g0) {
            VelocityTracker velocityTracker2 = this.i0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.d0;
            float y = motionEvent.getY() - this.e0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.f0 = true;
                this.d0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        WeakHashMap weakHashMap = aqc.a;
        sbd a = tpc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            hf9 hf9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = bm.M(8.0f) + i5;
                view.getLayoutParams().height = bm.M(64.0f) + i5;
                hf9Var.setPadding(0, bm.M(4.0f), 0, bm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = bm.M(24.0f) + i5;
                hf9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        kw1 kw1Var;
        t7 o7;
        a aVar;
        WeakHashMap weakHashMap = aqc.a;
        sbd a = tpc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = bm.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        mz8 mz8Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            mz8Var.getLayoutParams().width = getPanelWidth();
            mz8Var.setPadding(0, 0, i3, 0);
            mz8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        nt1 nt1Var = this.f;
        if (nt1Var != null && (o7 = (kw1Var = nt1Var.a).o7()) != null) {
            aVar = ((e) kw1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + ((View) o7.getParent()).getX()))) + bm.M(31.0f));
        }
        int max = Math.max(bm.M(200.0f), Math.min(bm.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            mz8Var.getLayoutParams().width = getPanelWidth();
            mz8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentTopic(long j) {
        this.L = j;
        this.s.f();
    }

    public void setMenuAvailable(boolean z) {
        int i;
        ImageView imageView = this.n;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setProgress(float f) {
        boolean z;
        int i = 0;
        if (this.y <= 0.0f && f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.y = Utilities.l(f);
        if (z && this.S != null) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.j0 && this.b0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new m8c(this, (byte) 0));
                this.k0.addListener(new r8c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(t63.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            nt1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= bm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            bm.w1(this.w);
        }
    }
}
