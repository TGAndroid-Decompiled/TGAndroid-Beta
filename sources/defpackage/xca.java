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
public abstract class xca extends FrameLayout implements vxb, nv7 {
    public static final int c0 = 0;
    public dda E;
    public wca F;
    public wca G;
    public wfb H;
    public int I;
    public boolean J;
    public final hf9 K;
    public final nmb L;
    public final kca M;
    public final lca N;
    public final hp9 O;
    public final lca P;
    public final pca Q;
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
    public final kq d;
    public byte e;
    public oca f;
    public final TextView h;
    public int n;
    public final gca r;
    public final s83 s;
    public final int w;
    public final tca x;
    public final sh4 y;

    public xca(nmb nmbVar, Context context, lca lcaVar, hp9 hp9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new lca();
        this.N = lcaVar;
        this.O = hp9Var;
        s83 s83Var = nmbVar.E;
        this.s = s83Var;
        this.L = nmbVar;
        this.w = nmbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        ezb.X(textView, cyb.d5, s83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        pca pcaVar = new pca(this, getContext());
        this.Q = pcaVar;
        gca gcaVar = new gca(this, context, s83Var);
        this.r = gcaVar;
        gcaVar.setClipToPadding(false);
        this.K = new hf9(gcaVar, true);
        sh4 sh4Var = new sh4(0, gcaVar);
        this.y = sh4Var;
        gcaVar.setLayoutManager(sh4Var);
        gcaVar.setNestedScrollingEnabled(true);
        tca tcaVar = new tca(this);
        this.x = tcaVar;
        gcaVar.setAdapter(tcaVar);
        addView(gcaVar);
        this.d = new kq(gcaVar);
        gcaVar.setOnScrollListener(new zo7(this, (byte) 23));
        gcaVar.setOnItemClickListener(new l0(this, nmbVar, (byte) 21));
        gcaVar.setOnItemLongClickListener(new jca(this, nmbVar));
        tcaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = cyb.b5;
        int u0 = cyb.u0(i, s83Var);
        this.b0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, h3f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        ezb.h(i, s83Var, view2);
        frameLayout.addView(view2, h3f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(pcaVar);
        frameLayout.addView(textView);
        kca kcaVar = new kca(this, getContext(), s83Var);
        this.M = kcaVar;
        kcaVar.setHint(hi6.M0(2131745476, null));
        frameLayout.addView(kcaVar, h3f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        wca wcaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) lj7.s1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                wcaVar = null;
            } else {
                wcaVar = (wca) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (wcaVar != null) {
                if (wcaVar.a != i2) {
                    wcaVar.d();
                } else {
                    return;
                }
            }
            wca wcaVar2 = new wca(i, j, storyItem);
            wcaVar2.c();
            if (sparseArray == null) {
                to6 to6Var = lj7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                to6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, wcaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        dib dibVar;
        wjb wjbVar;
        if (storyView != null) {
            int i = this.w;
            if (lj7.s1(i).O1().M(storyView) || lj7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(storyView.user_id));
            dda ddaVar = this.E;
            if (ddaVar != null) {
                TL_stories.StoryItem storyItem = ddaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new wjb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(X1);
                }
                agb agbVar = ddaVar.b;
                if (agbVar != null && (dibVar = agbVar.c) != null && (wjbVar = dibVar.E0) != null) {
                    return wjbVar.b(X1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(wca wcaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        tca tcaVar = this.x;
        int size = tcaVar.c.size();
        lca lcaVar = this.P;
        if (TextUtils.isEmpty(lcaVar.c) && !lcaVar.b) {
            h();
        }
        tcaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = wcaVar.i;
            if (wcaVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = si3.n(tL_storyReactionPublicRepost.peer_id);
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
        int T;
        float f;
        int i3 = 0;
        if (i == rv7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = lj7.s1(i4).g0.x(dlc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            dda ddaVar = this.E;
                            ddaVar.b = null;
                            ddaVar.a = storyItem;
                            f(this.a0, ddaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != rv7.d3) {
        } else {
            while (true) {
                gca gcaVar = this.r;
                if (i3 < gcaVar.getChildCount()) {
                    View childAt = gcaVar.getChildAt(i3);
                    if ((childAt instanceof fc9) && (T = RecyclerView.T(childAt)) >= 0) {
                        tca tcaVar = this.x;
                        if (T < tcaVar.c.size()) {
                            fc9 fc9Var = (fc9) childAt;
                            if (b(((qca) tcaVar.c.get(T)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            fc9Var.a(true, f);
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
        gca gcaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            gcaVar = this.r;
            if (i2 >= gcaVar.getChildCount()) {
                break;
            }
            View childAt = gcaVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U < i || i == -1) {
                view = childAt;
                i = U;
            }
            i2++;
        }
        if (i == 0) {
            paddingTop = (int) Math.max(0.0f, view.getY());
        } else if (i > 0) {
            paddingTop = 0;
        } else {
            paddingTop = gcaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            ada adaVar = (ada) this;
            int intValue = ((Integer) adaVar.getTag()).intValue();
            eda edaVar = adaVar.d0.e;
            yca ycaVar = edaVar.h;
            if (intValue == edaVar.F.getCurrentItem()) {
                ycaVar.setAlpha(Utilities.i(f / edaVar.d, 1.0f, 0.0f));
                ycaVar.setTranslationY((-(edaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), paddingTop, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != gcaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (gcaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (gcaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                kq kqVar = this.d;
                if (i3 > 0) {
                    kqVar.y((int) (-(gcaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.y((int) frameLayout.getTranslationY());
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
        wca wcaVar = this.F;
        if (wcaVar != null) {
            wcaVar.r.remove(this);
        }
        wca wcaVar2 = this.G;
        this.F = wcaVar2;
        if (wcaVar2 == null) {
            return;
        }
        ArrayList arrayList = wcaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, dda ddaVar) {
        this.a0 = j;
        this.E = ddaVar;
        h();
        g(false);
        if (ddaVar != null && ddaVar.a != null) {
            px7 n = px7.n(this.w);
            int i = ddaVar.a.id;
            if (j == n.getUserConfig().e()) {
                px7.l0.b(new jx7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        lca lcaVar = this.P;
        boolean z2 = lcaVar.b;
        pca pcaVar = this.Q;
        if (z2 != pcaVar.s || !z) {
            ValueAnimator valueAnimator = pcaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                pcaVar.x.cancel();
            }
            pcaVar.s = z2;
            if (!z) {
                pcaVar.r = 1.0f;
                pcaVar.invalidate();
            } else {
                pcaVar.e.set(pcaVar.n);
                pcaVar.f = pcaVar.c.getAlpha();
                pcaVar.h = pcaVar.d.getAlpha();
                pcaVar.r = 0.0f;
                pcaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                pcaVar.x = ofFloat;
                ofFloat.addUpdateListener(new daa(pcaVar, (byte) 2));
                pcaVar.x.addListener(new z09(pcaVar, (byte) 18));
                pcaVar.x.setDuration(250L);
                pcaVar.x.setInterpolator(f73.f);
                pcaVar.x.start();
            }
        }
        boolean z3 = lcaVar.a;
        xj9 xj9Var = pcaVar.w;
        if (z3) {
            wca wcaVar = this.F;
            if (wcaVar != null && wcaVar.f) {
                i = 2131231931;
            } else {
                i = 2131231926;
            }
        } else {
            i = 2131231929;
        }
        xj9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xca.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        wca wcaVar = this.F;
        if (wcaVar != null) {
            ArrayList arrayList = wcaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        rv7.f(i).b(this, rv7.A5);
        rv7.f(i).b(this, rv7.d3);
        setTag(2131296353, new dz(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        wca wcaVar = this.F;
        if (wcaVar != null) {
            wcaVar.r.remove(this);
        }
        int i = this.w;
        rv7.f(i).n(this, rv7.A5);
        rv7.f(i).n(this, rv7.d3);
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
        gca gcaVar = this.r;
        if (f != gcaVar.getPaddingBottom()) {
            gcaVar.setPadding(0, (int) f, 0, 0);
            gcaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = cyb.u0(cyb.b5, this.s);
            View view = this.a;
            if (view != null && u0 != this.b0) {
                this.b0 = u0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
