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
public final class zjc extends FrameLayout implements r28 {
    public static final int u0 = 0;
    public final FrameLayout H;
    public final View I;
    public final View J;
    public int K;
    public int L;
    public int M;
    public ValueAnimator N;
    public long O;
    public String P;
    public final ArrayList Q;
    public int R;
    public pjc S;
    public fic T;
    public boolean U;
    public final t7c V;
    public final i01 W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final z6c e;
    public ValueAnimator e0;
    public final yu1 f;
    public boolean f0;
    public float g0;
    public final s79 h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public VelocityTracker l0;
    public boolean m0;
    public final ImageView n;
    public ValueAnimator n0;
    public final TextPaint o0;
    public final HashMap p0;
    public final TextPaint q0;
    public final un9 r;
    public final TextPaint r0;
    public final ujc s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public zjc(Activity activity, int i, long j, z6c z6cVar, final yu1 yu1Var) {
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
        this.K = -1;
        this.M = cn.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setTypeface(cn.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(cn.M(16.0f));
        textPaint2.setTypeface(cn.o());
        textPaint3.setTextSize(cn.M(13.0f));
        textPaint4.setTextSize(cn.M(15.0f));
        hd9.o(textPaint5, cn.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = z6cVar;
        this.f = yu1Var;
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = fh2.p0(O0);
        this.c = p0;
        if (j == yuc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        s79 s79Var = new s79(activity, (byte) 18);
        this.h = s79Var;
        s79Var.setElevation(cn.M(9.0f));
        s79Var.setOutlineProvider(new tk((byte) 17));
        s79Var.setClipToOutline(true);
        s79Var.setOnTouchListener(new v72((byte) 28));
        addView(s79Var, eff.e(288, -1, 53));
        int i3 = cn.m;
        cq7 w1 = cq7.w1(i);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(20.0f));
        le0 le0Var = new le0((z6c) null);
        if (z) {
            le0Var.f(1);
            le0Var.p = 0.75f;
            yg0Var.setImageDrawable(le0Var);
            String M02 = uo6.M0(2131745463, null);
            i2 = i3;
            M0 = uo6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M02;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (O0 != null) {
                    chat = w1.O0(Long.valueOf(O0.linked_monoforum_id));
                } else {
                    chat = null;
                }
                chat = chat == null ? O0 : chat;
                if (chat == null) {
                    str = "";
                } else {
                    le0Var.p(chat);
                    yg0Var.g(chat, le0Var);
                    str = chat.title;
                }
                M0 = uo6.M0(2131743432, null);
            } else if (O0 != null) {
                le0Var.p(O0);
                yg0Var.g(O0, le0Var);
                str = O0.title;
                TLRPC.ChatFull P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                if (i4 > 0) {
                    M0 = uo6.H(',', "Members", i4);
                } else {
                    M0 = uo6.M0(2131743445, null);
                }
            } else {
                TLRPC.User b2 = w1.b2(Long.valueOf(j));
                if (b2 == null) {
                    str = "";
                } else {
                    le0Var.q(b2);
                    yg0Var.g(b2, le0Var);
                    str = lvc.r(b2);
                }
                M0 = uo6.M0(2131743445, null);
            }
        }
        irb irbVar = new irb(activity);
        int i5 = d7c.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        irbVar.setBackground(d7c.W(d7c.q1(0.06f, d7c.u0(i5, z6cVar)), 24, 24));
        irbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                yu1 yu1Var2 = yu1Var;
                switch (b) {
                    case 0:
                        wx1 wx1Var = yu1Var2.a;
                        wx1Var.r0.d();
                        if (wx1Var.k8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", wx1Var.getUserConfig().e());
                            wx1Var.presentFragment(new qz6(bundle, null));
                            return;
                        }
                        boolean p02 = fh2.p0(wx1Var.e);
                        TLRPC.Chat chat2 = wx1Var.e;
                        if (p02) {
                            wx1Var.presentFragment(ProfileActivity.m3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            wx1Var.presentFragment(ProfileActivity.m3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = wx1Var.f;
                            if (user2 != null) {
                                wx1Var.presentFragment(ProfileActivity.m3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        wx1 wx1Var2 = yu1Var2.a;
                        t7 t7Var = wx1Var2.n0;
                        if (t7Var != null && wx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.t();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = wx1Var2.n0.getPopupLayout();
                            d76 L = d76.L(wx1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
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
                                            drawable2 = new vi9(2131623944, cn.M(24.0f), cn.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = wx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (wx1Var2.getMessagesController().t2(wx1Var2.p6, wx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new fq1(wx1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new bl1(wx1Var2, L, (byte) 10), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, d7c.z8, d7c.y8, new uo1(wx1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof vi9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof yi9) {
                                                        yi9 yi9Var = (yi9) c8Var2.getImageView();
                                                        yi9Var.setAnimation((vi9) drawable3);
                                                        yi9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, d7c.z8, d7c.y8, new xq1(c8Var, (byte) 2));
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
        s79Var.addView(irbVar, eff.f(48.0f, -1, 51, cn.M(6.0f), i2 - cn.M(1.0f), cn.M(52.0f), 0));
        irbVar.addView(yg0Var, eff.f(40.0f, 40, 51, cn.M(6.0f), cn.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        int u02 = d7c.u0(i5, z6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        imageView.setBackground(d7c.d0(d7c.q1(0.06f, d7c.u0(i5, z6cVar)), 1, -1));
        imageView.setContentDescription(uo6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                yu1 yu1Var2 = yu1Var;
                switch (b) {
                    case 0:
                        wx1 wx1Var = yu1Var2.a;
                        wx1Var.r0.d();
                        if (wx1Var.k8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", wx1Var.getUserConfig().e());
                            wx1Var.presentFragment(new qz6(bundle, null));
                            return;
                        }
                        boolean p02 = fh2.p0(wx1Var.e);
                        TLRPC.Chat chat2 = wx1Var.e;
                        if (p02) {
                            wx1Var.presentFragment(ProfileActivity.m3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            wx1Var.presentFragment(ProfileActivity.m3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = wx1Var.f;
                            if (user2 != null) {
                                wx1Var.presentFragment(ProfileActivity.m3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        wx1 wx1Var2 = yu1Var2.a;
                        t7 t7Var = wx1Var2.n0;
                        if (t7Var != null && wx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.t();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = wx1Var2.n0.getPopupLayout();
                            d76 L = d76.L(wx1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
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
                                            drawable2 = new vi9(2131623944, cn.M(24.0f), cn.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = wx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (wx1Var2.getMessagesController().t2(wx1Var2.p6, wx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new fq1(wx1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new bl1(wx1Var2, L, (byte) 10), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, d7c.z8, d7c.y8, new uo1(wx1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof vi9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof yi9) {
                                                        yi9 yi9Var = (yi9) c8Var2.getImageView();
                                                        yi9Var.setAnimation((vi9) drawable3);
                                                        yi9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, d7c.z8, d7c.y8, new xq1(c8Var, (byte) 2));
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
        s79Var.addView(imageView, eff.f(40.0f, 40, 53, 0, cn.M(3.0f) + i2, cn.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(d7c.u0(i5, z6cVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        irbVar.addView(textView, eff.f(-2.0f, -1, 51, cn.M(58.0f), cn.M(7.0f), cn.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = d7c.s6;
        textView2.setTextColor(d7c.u0(i6, z6cVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        irbVar.addView(textView2, eff.f(-2.0f, -1, 51, cn.M(58.0f), cn.M(26.0f), cn.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cn.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new sjc(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232517);
        imageView2.setColorFilter(new PorterDuffColorFilter(d7c.u0(i6, z6cVar), mode));
        frameLayout.addView(imageView2, eff.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(uo6.M0(2131745398, null));
        editText.setHintTextColor(d7c.u0(i6, z6cVar));
        editText.setTextColor(d7c.u0(i5, z6cVar));
        editText.addTextChangedListener(new ms6(this, (byte) 23));
        frameLayout.addView(editText, eff.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        s79Var.addView(frameLayout, eff.f(48.0f, -1, 51, cn.M(12.0f) - M, (cn.M(56.0f) + i2) - M, cn.M(8.0f) - M, 0));
        un9 un9Var = new un9(activity, z6cVar);
        this.r = un9Var;
        un9Var.setLayoutManager(new bi6());
        un9Var.setPadding(0, cn.M(4.0f), 0, cn.M(8.0f));
        un9Var.setClipToPadding(false);
        un9Var.setVerticalScrollBarEnabled(false);
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        k93 k93Var = k93.h;
        rh3Var.i = k93Var;
        rh3Var.n(350L);
        rh3Var.d = (short) 160;
        un9Var.setItemAnimator(rh3Var);
        un9Var.setSelectorRadius(cn.M(16.0f));
        un9Var.setSelectorDrawableColor(d7c.q1(0.06f, d7c.u0(i5, z6cVar)));
        ujc ujcVar = new ujc(this);
        this.s = ujcVar;
        un9Var.setAdapter(ujcVar);
        un9Var.setOnItemClickListener(new k0(this, yu1Var, (byte) 22));
        un9Var.setOnItemLongClickListener((kn9) new l8a(this, yu1Var, (byte) 20));
        un9Var.l(new tjc(this, i, j));
        s79Var.addView(un9Var, eff.f(-1.0f, -1, 119, cn.M(8.0f), cn.M(100.0f) + i2, cn.M(8.0f), 0));
        t7c t7cVar = new t7c(activity, z6cVar, (byte) 13);
        this.V = t7cVar;
        t7cVar.setLayoutManager(new bi6(0, false));
        t7cVar.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        t7cVar.setClipToPadding(false);
        t7cVar.setHorizontalScrollBarEnabled(false);
        t7cVar.setOverScrollMode(2);
        rh3 rh3Var2 = new rh3();
        rh3Var2.m = false;
        rh3Var2.C = false;
        rh3Var2.o(k93Var);
        rh3Var2.n(320L);
        t7cVar.setItemAnimator(rh3Var2);
        i01 i01Var = new i01(this, (byte) 11);
        this.W = i01Var;
        t7cVar.setAdapter(i01Var);
        t7cVar.setOnItemClickListener(new nf9(this, (byte) 28));
        t7cVar.setVisibility(8);
        s79Var.addView(t7cVar, eff.f(36.0f, -1, 51, 0, cn.M(100.0f) + i2, 0, 0));
        int i7 = d7c.X5;
        int u03 = d7c.u0(i7, z6cVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, mr2.p(u03, 0)}));
        s79Var.addView(view, eff.f(cn.M(16.0f), -1, 51, 0, cn.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, mr2.p(u03, 0)}));
        s79Var.addView(view2, eff.e(-1, 24, 87));
        this.I = view;
        o();
        if (j > 0) {
            user = cq7.w1(i).b2(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((O0 != null && fh2.w(15, O0)) || lvc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(cn.M(25.0f));
            gradientDrawable.setColor(mr2.p(u03, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(cn.M(2.0f));
            frameLayout2.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(cn.o());
            int i8 = d7c.Bi;
            textView3.setTextColor(d7c.u0(i8, z6cVar));
            textView3.setText(uo6.M0(2131747885, null));
            textView3.setGravity(17);
            textView3.setPadding(cn.M(20.0f), 0, cn.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(cn.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231183).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(i8, z6cVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(d7c.Z(cn.M(22.0f), d7c.u0(d7c.xi, z6cVar)));
            slf.a(textView3);
            textView3.setOnClickListener(new i1c(this, yu1Var, (byte) 5));
            frameLayout2.addView(textView3, eff.c(44.0f, -2));
            s79Var.addView(frameLayout2, eff.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        s79Var.setBackgroundColor(d7c.u0(i7, z6cVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.M + this.L;
    }

    private void setTagsShown(boolean z) {
        float f;
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e0 = null;
        }
        float f2 = this.d0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new njc(this, (byte) 1));
        this.e0.addListener(new rjc(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(k93.h);
        this.e0.start();
    }

    public final void a(float f, float f2) {
        long j;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.N = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new njc(this, (byte) 2));
        this.N.addListener(new rjc(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > cn.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.N.setDuration(j);
        this.N.setInterpolator(k93.h);
        this.N.start();
    }

    public final void b(float f) {
        t7c t7cVar = this.V;
        int childCount = t7cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t7cVar.getChildAt(i);
            float V1 = cn.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        pjc pjcVar = this.S;
        if (pjcVar != null) {
            cn.r(pjcVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        cn.x1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == v28.m3) {
            if (this.d) {
                n();
            }
        } else if (i == v28.r4) {
            cn.e0(this.r, new zo0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = d7c.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        yu1 yu1Var = this.f;
        if (yu1Var != null && this.y > 0.0f) {
            yu1Var.a.H6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        int i = 0;
        this.f0 = false;
        if (this.y <= 0.0f) {
            i = 8;
        }
        setVisibility(i);
        return dispatchTouchEvent;
    }

    public final TLObject e(vjc vjcVar) {
        long n;
        cq7 w1 = cq7.w1(this.a);
        paa paaVar = vjcVar.b;
        if (paaVar != null) {
            n = paaVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = vjcVar.a;
            if (tL_forumTopic != null && this.c) {
                n = im3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return w1.b2(Long.valueOf(n));
        }
        return w1.O0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        cq7 w1 = cq7.w1(i);
        if (j == yuc.h(i).e()) {
            return uo6.M0(2131747937, null);
        }
        if (j == 2666000) {
            return uo6.M0(2131754205, null);
        }
        if (j >= 0) {
            return lvc.r(w1.b2(Long.valueOf(j)));
        }
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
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
        return this.M;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        if (this.b0 == 0 && this.c0 == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (!this.d && !this.c) {
            if (!TextUtils.isEmpty(this.P) || h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        if (this.S == null && this.R == 0 && !this.U && i()) {
            String str = this.P;
            long j = this.b0;
            Boolean bool = this.c0;
            gic gicVar = cq7.w1(this.a).m4;
            long j2 = -this.b;
            fic ficVar = this.T;
            ojc ojcVar = new ojc(this, str, j, bool);
            gicVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = gicVar.getMessagesController().n1(-j2);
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
            if (ficVar != null) {
                tL_messages_getForumTopics.offset_date = ficVar.a;
                tL_messages_getForumTopics.offset_id = ficVar.b;
                tL_messages_getForumTopics.offset_topic = ficVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.R = gicVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new rl7(gicVar, j2, ojcVar, (byte) 19));
        }
    }

    public final boolean k(vjc vjcVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = vjcVar.a;
            if (tL_forumTopic != null) {
                long j = this.b0;
                if (j == 0 || tL_forumTopic.icon_emoji_id == j) {
                    Boolean bool = this.c0;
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
        this.Q.clear();
        this.T = null;
        this.U = false;
        if (!i()) {
            return;
        }
        pjc pjcVar = new pjc(this, (byte) 0);
        this.S = pjcVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        cn.h3(pjcVar, j);
    }

    public final boolean m(vjc vjcVar) {
        String str;
        paa paaVar = vjcVar.b;
        String str2 = "";
        if (paaVar != null) {
            String f = f(paaVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(vjcVar);
            if (e instanceof TLRPC.User) {
                str2 = lvc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = vjcVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.P);
    }

    public final void n() {
        boolean z;
        float f;
        boolean z2;
        ArrayList m;
        boolean z3;
        String str;
        String str2;
        String str3;
        float f2;
        ArrayList arrayList;
        boolean z4;
        int visibility = getVisibility();
        ujc ujcVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && ujcVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = ujcVar.c;
        String str4 = ujcVar.d;
        zjc zjcVar = ujcVar.e;
        long j = zjcVar.b;
        int i = zjcVar.a;
        String str5 = zjcVar.P;
        boolean z5 = zjcVar.d;
        if (TextUtils.equals(str4, str5) && zjcVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ujcVar.d = zjcVar.P;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            m = null;
        } else {
            f = 0.0f;
            z2 = z;
            m = cq7.w1(i).m4.m(-j);
        }
        if (!z5) {
            i01 i01Var = zjcVar.W;
            ArrayList arrayList4 = zjcVar.a0;
            if (zjcVar.g()) {
                f2 = f;
                arrayList = (ArrayList) cq7.w1(i).m4.f.f(-j);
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
            if (zjcVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && zjcVar.h()) {
                zjcVar.b0 = 0L;
                str = null;
                zjcVar.c0 = null;
                zjcVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && zjcVar.d0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                wd8.a(maVar, true).c(i01Var);
            } else {
                z4 = true;
                i01Var.f();
            }
            zjcVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(zjcVar.P) && !zjcVar.h()) {
            arrayList2.add(new vjc(zjcVar));
        }
        if (z3) {
            ArrayList arrayList8 = cq7.w1(i).J1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                vjc vjcVar = new vjc(zjcVar);
                vjcVar.b = (paa) obj4;
                if (!TextUtils.isEmpty(zjcVar.P) && !zjcVar.m(vjcVar)) {
                    TLObject e = zjcVar.e(vjcVar);
                    if (e instanceof TLRPC.User) {
                        str3 = lvc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = fh2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(zjcVar.P)) {
                    }
                }
                arrayList2.add(vjcVar);
            }
            ujcVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (m != null) {
                int size3 = m.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = m.get(i5);
                    i5++;
                    vjc vjcVar2 = new vjc(zjcVar);
                    vjcVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(zjcVar.P) && !zjcVar.m(vjcVar2)) {
                        TLObject e2 = zjcVar.e(vjcVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = lvc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = fh2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(zjcVar.P)) {
                        }
                    }
                    if (zjcVar.k(vjcVar2)) {
                        arrayList2.add(vjcVar2);
                        hashSet.add(Long.valueOf(vjcVar2.a()));
                    }
                }
            }
            if (zjcVar.i()) {
                ArrayList arrayList9 = zjcVar.Q;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    vjc vjcVar3 = new vjc(zjcVar);
                    vjcVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (zjcVar.k(vjcVar3) && hashSet.add(Long.valueOf(vjcVar3.a()))) {
                        arrayList2.add(vjcVar3);
                    }
                }
            }
            ujcVar.E(arrayList3, z7);
        }
        this.r.post(new pjc(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 != null && (view = this.J) != null) {
            un9 un9Var = this.r;
            view2.setAlpha(Utilities.i(un9Var.computeVerticalScrollOffset() / cn.M(16.0f), 1.0f, 0.0f));
            if (this.H != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((un9Var.computeVerticalScrollRange() - un9Var.computeVerticalScrollOffset()) - un9Var.computeVerticalScrollExtent()) / cn.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        v28.f(i).a(this, v28.z5);
        v28.f(i).a(this, 2);
        v28.f(i).a(this, v28.m3);
        v28.e().a(this, v28.r4);
        if (g()) {
            gic gicVar = cq7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = gicVar.n;
            long j2 = -j;
            if (!gicVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - gicVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = gicVar.getMessagesController().n1(j2);
                tL_messages_getForumTopics.limit = 1;
                gicVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new vz2(gicVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v28.f(i).n(this, v28.z5);
        v28.f(i).n(this, 2);
        v28.f(i).n(this, v28.m3);
        v28.e().n(this, v28.r4);
        c();
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.g0 = motionEvent.getX();
            this.h0 = motionEvent.getY();
            this.i0 = false;
            this.j0 = true;
            this.k0 = this.y;
            VelocityTracker velocityTracker = this.l0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.l0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.j0) {
            VelocityTracker velocityTracker2 = this.l0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.g0;
            float y = motionEvent.getY() - this.h0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.i0 = true;
                this.g0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        WeakHashMap weakHashMap = b3d.a;
        ipd a = u2d.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.K) {
            this.K = i5;
            un9 un9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = cn.M(8.0f) + i5;
                view.getLayoutParams().height = cn.M(64.0f) + i5;
                un9Var.setPadding(0, cn.M(4.0f), 0, cn.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = cn.M(24.0f) + i5;
                un9Var.setPadding(0, cn.M(4.0f), 0, cn.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        wx1 wx1Var;
        t7 v7;
        a aVar;
        WeakHashMap weakHashMap = b3d.a;
        ipd a = u2d.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = cn.J0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.L;
        s79 s79Var = this.h;
        if (i3 != i5) {
            this.L = i3;
            s79Var.getLayoutParams().width = getPanelWidth();
            s79Var.setPadding(0, 0, i3, 0);
            s79Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        yu1 yu1Var = this.f;
        if (yu1Var != null && (v7 = (wx1Var = yu1Var.a).v7()) != null) {
            aVar = ((e) wx1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((v7.getWidth() / 2.0f) + (v7.getX() + ((View) v7.getParent()).getX()))) + cn.M(31.0f));
        }
        int max = Math.max(cn.M(200.0f), Math.min(cn.M(288.0f), (size - this.L) - i4));
        if (max != this.M) {
            this.M = max;
            s79Var.getLayoutParams().width = getPanelWidth();
            s79Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zjc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentTopic(long j) {
        this.O = j;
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
        if (z && this.V != null) {
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.m0 && this.e0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.n0 = ofFloat;
                ofFloat.addUpdateListener(new njc(this, (byte) 0));
                this.n0.addListener(new rjc(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(k93.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        yu1 yu1Var = this.f;
        if (yu1Var != null) {
            yu1Var.a.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= cn.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            cn.x1(this.w);
        }
    }
}
