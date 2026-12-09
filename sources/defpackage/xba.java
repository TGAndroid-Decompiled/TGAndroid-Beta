package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class xba extends FrameLayout implements fwb, zu7 {
    public static final int c0 = 0;
    public dca E;
    public wba F;
    public wba G;
    public meb H;
    public int I;
    public boolean J;
    public final le9 K;
    public final zkb L;
    public final kba M;
    public final lba N;
    public final xx9 O;
    public final lba P;
    public final pba Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Drawable V;
    public boolean W;
    public final View a;
    public long a0;
    public final View b;
    public int b0;
    public final FrameLayout c;
    public final jq d;
    public byte e;
    public oba f;
    public final TextView h;
    public int n;
    public final gba r;
    public final g83 s;
    public final int w;
    public final tba x;
    public final eh4 y;

    public xba(zkb zkbVar, Context context, lba lbaVar, xx9 xx9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new lba();
        this.N = lbaVar;
        this.O = xx9Var;
        g83 g83Var = zkbVar.E;
        this.s = g83Var;
        this.L = zkbVar;
        this.w = zkbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        lxb.X(textView, nwb.j5, g83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        pba pbaVar = new pba(this, getContext());
        this.Q = pbaVar;
        gba gbaVar = new gba(this, context, g83Var);
        this.r = gbaVar;
        gbaVar.setClipToPadding(false);
        this.K = new le9(gbaVar, true);
        eh4 eh4Var = new eh4(0, gbaVar);
        this.y = eh4Var;
        gbaVar.setLayoutManager(eh4Var);
        gbaVar.setNestedScrollingEnabled(true);
        tba tbaVar = new tba(this);
        this.x = tbaVar;
        gbaVar.setAdapter(tbaVar);
        addView(gbaVar);
        this.d = new jq(gbaVar);
        gbaVar.setOnScrollListener(new no7(this, (byte) 23));
        gbaVar.setOnItemClickListener(new l0(this, zkbVar, (byte) 21));
        gbaVar.setOnItemLongClickListener(new jba(this, zkbVar));
        tbaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = nwb.h5;
        int w0 = nwb.w0(i, g83Var);
        this.b0 = w0;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        frameLayout.addView(view, k1f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        lxb.h(i, g83Var, view2);
        frameLayout.addView(view2, k1f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(pbaVar);
        frameLayout.addView(textView);
        kba kbaVar = new kba(this, getContext(), g83Var);
        this.M = kbaVar;
        kbaVar.setHint(kh6.M0(2131745500, null));
        frameLayout.addView(kbaVar, k1f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        wba wbaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) xi7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                wbaVar = null;
            } else {
                wbaVar = (wba) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (wbaVar != null) {
                if (wbaVar.a != i2) {
                    wbaVar.d();
                } else {
                    return;
                }
            }
            wba wbaVar2 = new wba(i, j, storyItem);
            wbaVar2.c();
            if (sparseArray == null) {
                wn6 wn6Var = xi7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                wn6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, wbaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        pgb pgbVar;
        iib iibVar;
        if (storyView != null) {
            int i = this.w;
            if (xi7.s1(i).O1().M(storyView) || xi7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(storyView.user_id));
            dca dcaVar = this.E;
            if (dcaVar != null) {
                TL_stories.StoryItem storyItem = dcaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new iib(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                qeb qebVar = dcaVar.b;
                if (qebVar != null && (pgbVar = qebVar.c) != null && (iibVar = pgbVar.E0) != null) {
                    return iibVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(wba wbaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        tba tbaVar = this.x;
        int size = tbaVar.c.size();
        lba lbaVar = this.P;
        if (TextUtils.isEmpty(lbaVar.c) && !lbaVar.b) {
            h();
        }
        tbaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = wbaVar.i;
            if (wbaVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = gi3.n(tL_storyReactionPublicRepost.peer_id);
                        arrayList2.add(storyItem);
                    }
                }
                this.I = arrayList.size();
                if (!arrayList2.isEmpty()) {
                    this.H.F(arrayList2);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        float f;
        int i3 = 0;
        if (i == dv7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = xi7.s1(i4).g0.x(njc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            dca dcaVar = this.E;
                            dcaVar.b = null;
                            dcaVar.a = storyItem;
                            f(this.a0, dcaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != dv7.d3) {
        } else {
            while (true) {
                gba gbaVar = this.r;
                if (i3 < gbaVar.getChildCount()) {
                    View childAt = gbaVar.getChildAt(i3);
                    if ((childAt instanceof kb9) && (S = RecyclerView.S(childAt)) >= 0) {
                        tba tbaVar = this.x;
                        if (S < tbaVar.c.size()) {
                            kb9 kb9Var = (kb9) childAt;
                            if (b(((qba) tbaVar.c.get(S)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            kb9Var.a(true, f);
                        }
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gba gbaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            gbaVar = this.r;
            if (i2 >= gbaVar.getChildCount()) {
                break;
            }
            View childAt = gbaVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        if (i == 0) {
            paddingTop = (int) Math.max(0.0f, view.getY());
        } else if (i > 0) {
            paddingTop = 0;
        } else {
            paddingTop = gbaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            aca acaVar = (aca) this;
            int intValue = ((Integer) acaVar.getTag()).intValue();
            eca ecaVar = acaVar.d0.e;
            yba ybaVar = ecaVar.h;
            if (intValue == ecaVar.F.getCurrentItem()) {
                ybaVar.setAlpha(Utilities.i(f / ecaVar.d, 1.0f, 0.0f));
                ybaVar.setTranslationY((-(ecaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), paddingTop, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != gbaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (gbaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (gbaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                jq jqVar = this.d;
                if (i3 > 0) {
                    jqVar.z((int) (-(gbaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jqVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, bm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        wba wbaVar = this.F;
        if (wbaVar != null) {
            wbaVar.r.remove(this);
        }
        wba wbaVar2 = this.G;
        this.F = wbaVar2;
        if (wbaVar2 == null) {
            return;
        }
        ArrayList arrayList = wbaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, dca dcaVar) {
        this.a0 = j;
        this.E = dcaVar;
        h();
        g(false);
        if (dcaVar != null && dcaVar.a != null) {
            cx7 n = cx7.n(this.w);
            int i = dcaVar.a.id;
            if (j == n.getUserConfig().e()) {
                cx7.l0.b(new vw7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        lba lbaVar = this.P;
        boolean z2 = lbaVar.b;
        pba pbaVar = this.Q;
        if (z2 != pbaVar.s || !z) {
            ValueAnimator valueAnimator = pbaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                pbaVar.x.cancel();
            }
            pbaVar.s = z2;
            if (!z) {
                pbaVar.r = 1.0f;
                pbaVar.invalidate();
            } else {
                pbaVar.e.set(pbaVar.n);
                pbaVar.f = pbaVar.c.getAlpha();
                pbaVar.h = pbaVar.d.getAlpha();
                pbaVar.r = 0.0f;
                pbaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                pbaVar.x = ofFloat;
                ofFloat.addUpdateListener(new y8a(pbaVar, (byte) 3));
                pbaVar.x.addListener(new h39(pbaVar, (byte) 17));
                pbaVar.x.setDuration(250L);
                pbaVar.x.setInterpolator(t63.f);
                pbaVar.x.start();
            }
        }
        boolean z3 = lbaVar.a;
        bj9 bj9Var = pbaVar.w;
        if (z3) {
            wba wbaVar = this.F;
            if (wbaVar != null && wbaVar.f) {
                i = 2131231931;
            } else {
                i = 2131231926;
            }
        } else {
            i = 2131231929;
        }
        bj9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xba.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        wba wbaVar = this.F;
        if (wbaVar != null) {
            ArrayList arrayList = wbaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        dv7.f(i).b(this, dv7.A5);
        dv7.f(i).b(this, dv7.d3);
        setTag(2131296353, new ez(this, (byte) 18));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        wba wbaVar = this.F;
        if (wbaVar != null) {
            wbaVar.r.remove(this);
        }
        int i = this.w;
        dv7.f(i).n(this, dv7.A5);
        dv7.f(i).n(this, dv7.d3);
        setTag(2131296353, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListBottomPadding(float f) {
        gba gbaVar = this.r;
        if (f != gbaVar.getPaddingBottom()) {
            gbaVar.setPadding(0, (int) f, 0, 0);
            gbaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = nwb.w0(nwb.h5, this.s);
            View view = this.a;
            if (view != null && w0 != this.b0) {
                this.b0 = w0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
