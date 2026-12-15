package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private a31 bulletinDelegate;
    protected boolean finishing;
    protected boolean fragmentBeginToShow;
    public View fragmentView;
    private Runnable fullyVisibleListener;
    protected boolean inBubbleMode;
    protected boolean inMenuMode;
    protected boolean inPreviewMode;
    public boolean isFinished;
    private boolean isFullyVisible;
    private ViewGroup listViewForSimpleGlass;
    protected View navigationBarFadeView;
    protected Dialog parentDialog;
    protected gr5 parentLayout;
    private lh0 previewDelegate;
    private boolean removingFromStack;
    protected ayb resourceProvider;
    public ArrayList<jh0> sheetsStack;
    protected cva simpleActionBar;
    private ova simpleButtonMenuHost;
    private oh0 simpleGlass;
    private lva simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = glc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final m45 glassEngine = new m45();
    private final ayb themedColors = new zd(this, (byte) 1);
    protected vw5 mSystemInsets = vw5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new ih0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        t54 u;
        if (eVar != null) {
            if (!eVar.hasShownFullyVisibleSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (u = ((ActionBarLayout) eVar.getParentLayout()).u()) != null && u.hasShownFullyVisibleSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean hasSheets(e eVar) {
        t54 u;
        if (eVar != null) {
            if (!eVar.hasShownSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (u = ((ActionBarLayout) eVar.getParentLayout()).u()) != null && u.hasShownSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(jh0 jh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        qmb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = jh0Var;
            jh0Var.n(new oe8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(jh0Var);
        updateSheetsVisibility();
    }

    public boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return true;
    }

    public boolean allowPresentFragment() {
        return true;
    }

    public void attachSheets(b bVar) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if (jh0Var != null && jh0Var.x()) {
                    bm.E2(jh0Var.d());
                    bVar.addView(jh0Var.d());
                }
            }
        }
    }

    public boolean canBeginSlide() {
        return true;
    }

    public void checkSystemBarColors() {
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ((LaunchActivity) parentActivity).H(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<jh0> arrayList2 = this.sheetsStack;
                if (size >= 0) {
                    arrayList2.get(size).a(true);
                    size--;
                } else {
                    arrayList2.clear();
                    return;
                }
            }
        }
    }

    public void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            this.fragmentView = null;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            bm.E2(cvaVar);
            this.simpleActionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    public boolean clipsScrimUnderOccluders() {
        return false;
    }

    public boolean closeLastFragment() {
        return false;
    }

    public boolean closeOpenMenuOverlay(boolean z) {
        lva lvaVar = this.simpleMenuOverlay;
        if (lvaVar != null && lvaVar.I) {
            if (z) {
                lvaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    this.sheetsStack.get(size).p();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public a createActionBar(Context context) {
        gr5 gr5Var;
        a aVar = new a(context, getResourceProvider());
        gzb.h(eyb.m8, this.themedColors, aVar);
        gzb.l(aVar, 3, eyb.n8, this.themedColors);
        gzb.a(aVar, eyb.t8, this.themedColors, true);
        gzb.l(aVar, 1, eyb.p8, this.themedColors);
        gzb.b(aVar, eyb.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((gr5Var = this.parentLayout) == null || !((ActionBarLayout) gr5Var).T0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public o createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof px) && getLastSheet().s()) {
                return ((px) getLastSheet()).L;
            }
            gr5 gr5Var = this.parentLayout;
            if ((gr5Var instanceof ActionBarLayout) && ((ActionBarLayout) gr5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof px)) {
                px pxVar = (px) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
                if (pxVar.s()) {
                    return pxVar.L;
                }
            }
        }
        o oVar = new o(this);
        px pxVar2 = oVar.L;
        addSheet(pxVar2);
        bz0.a(pxVar2);
        return oVar;
    }

    public qmb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        qmb qmbVar = new qmb(this);
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).b) {
            qmbVar.r1 = true;
        }
        this.sheetsStack.add(qmbVar);
        updateSheetsVisibility();
        return qmbVar;
    }

    public cva createSimpleActionBar(Context context) {
        gr5 gr5Var;
        cva cvaVar = new cva(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((gr5Var = this.parentLayout) == null || !((ActionBarLayout) gr5Var).T0)) {
            return cvaVar;
        }
        cvaVar.setOccupyStatusBar(false);
        return cvaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if (jh0Var != null && jh0Var.x()) {
                    bm.E2(jh0Var.d());
                }
            }
        }
    }

    public void dismissCurrentDialog() {
        Dialog dialog = this.visibleDialog;
        if (dialog == null) {
            return;
        }
        try {
            dialog.dismiss();
            this.visibleDialog = null;
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = bm.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        lh0 lh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (lh0Var = this.previewDelegate) != null) {
            ((gl3) ((un9) lh0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null) {
            ((ActionBarLayout) gr5Var).s();
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public o getArticleViewer() {
        if ((getLastSheet() instanceof px) && getLastSheet().s()) {
            return ((px) getLastSheet()).L;
        }
        gr5 gr5Var = this.parentLayout;
        if ((gr5Var instanceof ActionBarLayout) && ((ActionBarLayout) gr5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof px)) {
            px pxVar = (px) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
            if (pxVar.s()) {
                return pxVar.L;
            }
            return null;
        }
        return null;
    }

    public br5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public oh0 getBaseSimpleGlass() {
        oh0 oh0Var = this.simpleGlass;
        if (oh0Var == null) {
            oh0 oh0Var2 = new oh0(this.glassEngine, new i6(this, (byte) 3));
            this.simpleGlass = oh0Var2;
            return oh0Var2;
        }
        return oh0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public a31 getBulletinDelegate() {
        return this.bulletinDelegate;
    }

    public FrameLayout getBulletinLayoutContainer() {
        return getLayoutContainer();
    }

    public int getClassGuid() {
        return this.classGuid;
    }

    public ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(getAccountInstance().a);
    }

    public by2 getContactsController() {
        return by2.r(getAccountInstance().a);
    }

    public Context getContext() {
        return getParentActivity();
    }

    public int getCurrentAccount() {
        return this.currentAccount;
    }

    public Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        return null;
    }

    public lt3 getDownloadController() {
        return lt3.q(getAccountInstance().a);
    }

    public kw3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return kw3.b;
        }
        return kw3.a;
    }

    public xf4 getFileLoader() {
        return xf4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && gr5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public f05 getGiftAuctionsController() {
        return f05.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) gr5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public jm0 getItemOptionsGlassColors() {
        return null;
    }

    public jh0 getLastSheet() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public qmb getLastStoryViewer() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof qmb) && this.sheetsStack.get(size).s()) {
                    return (qmb) this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public FrameLayout getLayoutContainer() {
        View view = this.fragmentView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                return (FrameLayout) parent;
            }
            return null;
        }
        return null;
    }

    public eg9 getListViewForSimpleGlass() {
        return null;
    }

    public ck6 getLocationController() {
        return ck6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.y();
    }

    public qy6 getMediaDataController() {
        return qy6.d0(getAccountInstance().a);
    }

    public mj7 getMessagesController() {
        return mj7.s1(getAccountInstance().a);
    }

    public am7 getMessagesStorage() {
        return am7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = eyb.u0(eyb.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if (jh0Var.x()) {
                    u0 = jh0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public sv7 getNotificationCenter() {
        return sv7.f(getAccountInstance().a);
    }

    public qx7 getNotificationsController() {
        return qx7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public qmb getOrCreateStoryViewer(int i) {
        qmb qmbVar;
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        qmb qmbVar2 = null;
        if (!arrayList.isEmpty() && (o40.h(1, this.sheetsStack) instanceof qmb)) {
            qmbVar = (qmb) o40.h(1, this.sheetsStack);
        } else {
            qmbVar = null;
        }
        if (qmbVar != null && qmbVar.h != i) {
            qmbVar.o(true);
            removeSheet(qmbVar);
        } else {
            qmbVar2 = qmbVar;
        }
        if (qmbVar2 == null) {
            qmb qmbVar3 = new qmb(this);
            gr5 gr5Var = this.parentLayout;
            if (gr5Var != null && ((ActionBarLayout) gr5Var).b) {
                qmbVar3.r1 = true;
            }
            this.sheetsStack.add(qmbVar3);
            updateSheetsVisibility();
            return qmbVar3;
        }
        return qmbVar2;
    }

    public Activity getParentActivity() {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null) {
            return gr5Var.getParentActivity();
        }
        return null;
    }

    public gr5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public ayb getResourceProvider() {
        return this.resourceProvider;
    }

    public k7a getScrollViewForSimpleGlass() {
        return null;
    }

    public t6a getSecretChatHelper() {
        return t6a.i(getAccountInstance().a);
    }

    public rga getSendMessagesHelper() {
        return rga.B(getAccountInstance().a);
    }

    public cva getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public lva getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            cva cvaVar = this.simpleActionBar;
            if (cvaVar != null && (cvaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        lva lvaVar = this.simpleMenuOverlay;
        if (lvaVar == null || lvaVar.getParent() != viewGroup) {
            lva lvaVar2 = this.simpleMenuOverlay;
            if (lvaVar2 != null) {
                lvaVar2.a(false);
                bm.E2(this.simpleMenuOverlay);
            }
            lva lvaVar3 = new lva(viewGroup.getContext());
            this.simpleMenuOverlay = lvaVar3;
            viewGroup.addView(lvaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<izb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return eyb.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return eyb.P0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return eyb.U0(str);
    }

    public glc getUserConfig() {
        return glc.h(getAccountInstance().a);
    }

    public Dialog getVisibleDialog() {
        return this.visibleDialog;
    }

    public boolean hasForceLightStatusBar() {
        return false;
    }

    public boolean hasOwnBackground() {
        return this.hasOwnBackground;
    }

    public boolean hasSheet() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).h()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasShownSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasStoryViewer() {
        if (getLastStoryViewer() != null) {
            return true;
        }
        return false;
    }

    public boolean hideKeyboardOnShow() {
        return true;
    }

    public boolean isActionBarCrossfadeEnabled() {
        if (this.actionBar != null) {
            return true;
        }
        return false;
    }

    public boolean isBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public boolean isBotView(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                this.sheetsStack.get(i);
            }
        }
        return false;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public boolean isInBubbleMode() {
        return this.inBubbleMode;
    }

    public boolean isInPreviewMode() {
        return this.inPreviewMode;
    }

    public boolean isLastFragment() {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && gr5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || eyb.A0().o()) {
                ayb resourceProvider = getResourceProvider();
                int i = eyb.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = eyb.q8;
                } else if (this.simpleActionBar != null) {
                    i = eyb.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = eyb.v0(null, i, true);
                }
                if (hp2.h(v0) <= 0.699999988079071d) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public boolean isRemovingFromStack() {
        return this.removingFromStack;
    }

    public boolean isStoryViewer(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if ((jh0Var instanceof qmb) && view == ((qmb) jh0Var).s) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    public boolean isSupportEdgeToEdge() {
        return false;
    }

    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void movePreviewFragment(float r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.e.movePreviewFragment(float):void");
    }

    public boolean needDelayOpenAnimation() {
        return false;
    }

    public boolean onBackPressed(boolean z) {
        if (closeOpenMenuOverlay(z)) {
            return false;
        }
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
            }
            return false;
        }
        return true;
    }

    public void onBecomeFullyHidden() {
        this.isFullyVisible = false;
        updateSheetsVisibility();
    }

    public void onBecomeFullyVisible() {
        String title;
        this.isFullyVisible = true;
        if (((AccessibilityManager) org.telegram.messenger.a.b.getSystemService("accessibility")).isEnabled()) {
            a actionBar = getActionBar();
            if (actionBar == null) {
                cva cvaVar = this.simpleActionBar;
                if (cvaVar != null) {
                    title = cvaVar.getTitle();
                }
            } else {
                title = actionBar.getTitle();
            }
            if (!TextUtils.isEmpty(title)) {
                setParentActivityTitle(title);
            }
        }
        Runnable runnable = this.fullyVisibleListener;
        if (runnable != null) {
            this.fullyVisibleListener = null;
            runnable.run();
        }
        updateSheetsVisibility();
        checkSystemBarColors();
    }

    public void onBeginSlide() {
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing()) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            s6 s6Var = aVar.F;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
    }

    public AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    public boolean onFragmentCreate() {
        return true;
    }

    public void onFragmentDestroy() {
        boolean z;
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.isFinished = true;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setEnabled(false);
        }
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !bm.R1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (eyb.v0(null, eyb.m8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            bm.n3(parentActivity, z);
        }
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                jh0 jh0Var = this.sheetsStack.get(size);
                jh0Var.b(false);
                jh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public pdd onInsetsInternal(View view, pdd pddVar) {
        int i;
        int i2 = 0;
        vw5 I0 = bm.I0(pddVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            cva cvaVar = this.simpleActionBar;
            if (cvaVar != null && cvaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, bm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            oh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < bm.M(40.0f)) {
                i2 = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i2);
        }
        int i3 = I0.a;
        int i4 = I0.b;
        int i5 = I0.c;
        int i6 = I0.d;
        this.bottomInset = i6;
        onInsets(i3, i4, i5, i6);
        return pdd.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            s6 s6Var = aVar.F;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
        lva lvaVar = this.simpleMenuOverlay;
        if (lvaVar != null) {
            lvaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            qmb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            pmb pmbVar = lastStoryViewer.A0;
            if (pmbVar != null) {
                pmbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!ug6.a(lastStoryViewer.B0)) {
                rg6 rg6Var = lastStoryViewer.E0;
                if (rg6Var != null) {
                    rg6Var.e(0L, null);
                }
                qg6 qg6Var = lastStoryViewer.B0;
                if (qg6Var != null) {
                    if (qg6Var.n) {
                        qg6Var.d();
                    } else {
                        qg6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            nn9 nn9Var = lastStoryViewer.u1;
            if (nn9Var != null) {
                nn9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.W();
        }
        if (getLastStoryViewer() != null) {
            qmb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().W0(false);
            }
            nn9 nn9Var = lastStoryViewer.u1;
            if (nn9Var != null) {
                nn9Var.a(false);
            }
            getLastStoryViewer().U();
        }
    }

    public void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.inTransitionAnimation = false;
    }

    public void onTransitionAnimationStart(boolean z, boolean z2) {
        this.inTransitionAnimation = true;
        if (z) {
            this.fragmentBeginToShow = true;
        }
    }

    public void onViewCreated(View view) {
        this.glassEngine.i(view);
    }

    public View performCreateView(Context context) {
        eg9 eg9Var;
        int i;
        View createView = createView(context);
        eg9 listViewForSimpleGlass = getListViewForSimpleGlass();
        k7a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            eg9Var = listViewForSimpleGlass;
        } else {
            eg9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = eg9Var;
        if (eg9Var != null && (createView instanceof FrameLayout)) {
            oh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                ayb aybVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new nh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                m45 m45Var = baseSimpleGlass.a;
                m45Var.getClass();
                scrollViewForSimpleGlass.M.add(new g45(m45Var, scrollViewForSimpleGlass));
                h45 h45Var = new h45(m45Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(h45Var)) {
                    scrollViewForSimpleGlass.K.add(h45Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, aybVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            cva cvaVar = this.simpleActionBar;
            if (cvaVar != null && cvaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, bm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            oh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = j3f.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        gr5 gr5Var;
        if (allowPresentFragment() && (gr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) gr5Var;
            actionBarLayout.getClass();
            dr5 dr5Var = new dr5(eVar);
            dr5Var.b = z;
            dr5Var.c = z2;
            dr5Var.d = true;
            dr5Var.e = false;
            dr5Var.f = null;
            if (actionBarLayout.Q(dr5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        gr5 gr5Var;
        if (allowPresentFragment() && (gr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) gr5Var;
            actionBarLayout.getClass();
            dr5 dr5Var = new dr5(eVar);
            dr5Var.e = true;
            if (actionBarLayout.Q(dr5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        gr5 gr5Var;
        if (allowPresentFragment() && (gr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) gr5Var;
            actionBarLayout.getClass();
            dr5 dr5Var = new dr5(eVar);
            dr5Var.e = true;
            dr5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.Q(dr5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        gr5 gr5Var;
        if (!this.isFinished && (gr5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) gr5Var).b0(this, z);
            }
        }
    }

    public void removeSheet(jh0 jh0Var) {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(jh0Var);
        updateSheetsVisibility();
    }

    public void resetFragment() {
        if (this.isFinished) {
            clearViews();
            this.isFinished = false;
            this.finishing = false;
        }
    }

    public void resumeDelayedFragmentAnimation() {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) gr5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                bm.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(a31 a31Var) {
        this.bulletinDelegate = a31Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            trb.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null) {
            gr5Var.setFragmentPanTranslationOffset(i);
        }
    }

    public void setFragmentView(View view) {
        this.fragmentView = view;
    }

    public void setHasOwnBackground(boolean z) {
        this.hasOwnBackground = z;
    }

    public void setInBubbleMode(boolean z) {
        this.inBubbleMode = z;
    }

    public void setInMenuMode(boolean z) {
        this.inMenuMode = z;
    }

    public void setInPreviewMode(boolean z) {
        this.inPreviewMode = z;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setOccupyStatusBar(!z);
        }
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                jh0 jh0Var = this.sheetsStack.get(i2);
                if (jh0Var != null) {
                    jh0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).D0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (bm.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            bm.k3(parentActivity, z);
            gr5 gr5Var = this.parentLayout;
            if (gr5Var != null) {
                gr5Var.setNavigationBarColor(i);
            }
        }
    }

    public void setParentActivityTitle(CharSequence charSequence) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            parentActivity.setTitle(charSequence);
        }
    }

    public void setParentFragment(e eVar) {
        setParentLayout(eVar.parentLayout);
        this.fragmentView = createView(this.parentLayout.getView().getContext());
    }

    public void setParentGlass(RectF rectF, Runnable runnable) {
        if (this.simpleGlass != null) {
            m45 m45Var = this.glassEngine;
            RectF rectF2 = m45Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    m45Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                m45Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(gr5 gr5Var) {
        boolean z;
        gr5 gr5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != gr5Var) {
            this.parentLayout = gr5Var;
            if (gr5Var != null && ((ActionBarLayout) gr5Var).f) {
                z = true;
            } else {
                z = false;
            }
            this.inBubbleMode = z;
            View view = this.fragmentView;
            if (view != null) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2 != null) {
                    try {
                        onRemoveFromParent();
                        viewGroup2.removeViewInLayout(this.fragmentView);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                gr5 gr5Var3 = this.parentLayout;
                if (gr5Var3 != null && gr5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                gr5 gr5Var4 = this.parentLayout;
                if (gr5Var4 != null && gr5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (gr5Var2 = this.parentLayout) != null && gr5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                bm.E2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    cva createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 0));
                    return;
                }
                return;
            }
            gr5 gr5Var5 = this.parentLayout;
            if (gr5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(gr5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.u0 = this;
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.isPaused == z) {
            return;
        }
        if (z) {
            onPause();
        } else {
            onResume();
        }
    }

    public void setPreviewDelegate(lh0 lh0Var) {
        this.previewDelegate = lh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(ayb aybVar) {
        this.resourceProvider = aybVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.S(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.L) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(e41 e41Var) {
        float f;
        i31 i31Var = e41Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && i31Var != null && i31Var.canHaveGlassBackground()) {
            final rm0 c = this.simpleGlass.c.c(i31Var, null, false);
            c.q(s4e.c(getResourceProvider()));
            if (e41Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(bm.M(f));
            i31Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    m45 m45Var = e.this.glassEngine;
                    ArrayList arrayList = m45Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((l45) arrayList.get(size)).b == c && ((l45) arrayList.remove(size)).i) {
                            m45Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public gr5[] showAsSheet(e eVar, kh0 kh0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        gr5[] gr5VarArr = {new ar5(getParentActivity(), new m0(r8, (byte) 29))};
        gr5VarArr[0].setIsSheet(true);
        LaunchActivity.I1.Q.add(gr5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), kh0Var, eVar.isSupportEdgeToEdge(), eVar, gr5VarArr, r8);
        vy0[] vy0VarArr = {dVar};
        if (kh0Var != null) {
            dVar.n0(false);
            vy0VarArr[0].T0 = kh0Var.a;
        }
        vy0 vy0Var = vy0VarArr[0];
        eVar.parentDialog = vy0Var;
        vy0Var.Q0 = true;
        vy0Var.show();
        return gr5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        gr5 gr5Var;
        if (dialog != null && (gr5Var = this.parentLayout) != null && !((ActionBarLayout) gr5Var).y()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<jh0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).t(dialog)) {
                            return dialog;
                        }
                    }
                }
                try {
                    Dialog dialog2 = this.visibleDialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                        this.visibleDialog = null;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new bg(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        lva simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.I) {
                return true;
            }
            ova ovaVar = this.simpleButtonMenuHost;
            if (ovaVar == null) {
                ovaVar = new ova(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = ovaVar;
            }
            ova ovaVar2 = ovaVar;
            if (!ovaVar.f) {
                ovaVar.e = view;
            }
            boolean z2 = ovaVar2.f;
            if (!z2) {
                ovaVar2.n = z;
            }
            if (!z2) {
                ovaVar2.r = rectF;
                ovaVar2.s = i;
                ovaVar2.w = i2;
            }
            simpleMenuOverlay.setOnClosed(runnable);
            simpleMenuOverlay.f(this.simpleButtonMenuHost, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
            return true;
        }
        return false;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && (activity = (actionBarLayout = (ActionBarLayout) gr5Var).R0) != null) {
            if (actionBarLayout.a0) {
                AnimatorSet animatorSet = actionBarLayout.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.L = null;
                }
                if (actionBarLayout.F0 != null) {
                    actionBarLayout.H();
                } else if (actionBarLayout.G0 != null) {
                    actionBarLayout.K();
                }
                actionBarLayout.s.invalidate();
            }
            if (intent != null) {
                activity.startActivityForResult(intent, i);
            }
        }
    }

    public void updateSheetsVisibility() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                jh0Var.b(z);
            }
        }
    }

    public boolean useFadeDrawableForActionBar() {
        return true;
    }

    public boolean useSimpleActionBar() {
        return false;
    }

    public void whenFullyVisible(Runnable runnable) {
        this.fullyVisibleListener = runnable;
    }

    public void removeSelfFromStack() {
        removeSelfFromStack(false);
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onBottomSheetCreated() {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        gr5 gr5Var;
        if (this.isFinished || (gr5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) gr5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        gr5 gr5Var;
        return allowPresentFragment() && (gr5Var = this.parentLayout) != null && ((ActionBarLayout) gr5Var).S(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        gr5 gr5Var;
        return allowPresentFragment() && (gr5Var = this.parentLayout) != null && ((ActionBarLayout) gr5Var).R(eVar);
    }

    public boolean presentFragment(dr5 dr5Var) {
        gr5 gr5Var;
        return allowPresentFragment() && (gr5Var = this.parentLayout) != null && ((ActionBarLayout) gr5Var).Q(dr5Var);
    }

    public void onSlideProgress(boolean z, float f) {
    }

    public void onTransitionAnimationProgress(boolean z, float f) {
    }

    public void prepareFragmentToSlide(boolean z, boolean z2) {
    }

    public void onActivityResultFragment(int i, int i2, Intent intent) {
    }

    public void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
    }

    public qmb getOrCreateStoryViewer() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        qmb qmbVar = (arrayList.isEmpty() || !(o40.h(1, this.sheetsStack) instanceof qmb)) ? null : (qmb) o40.h(1, this.sheetsStack);
        if (qmbVar == null) {
            qmbVar = new qmb(this);
            gr5 gr5Var = this.parentLayout;
            if (gr5Var != null && ((ActionBarLayout) gr5Var).b) {
                qmbVar.r1 = true;
            }
            this.sheetsStack.add(qmbVar);
            updateSheetsVisibility();
        }
        return qmbVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, t06 t06Var, boolean z) {
        showSimpleMenu(view, t06Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, t06 t06Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = t06Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            t06Var.p = new hh0(this, (byte) 0);
        } else {
            t06Var.c0();
        }
    }

    public gr5[] showAsSheet(e eVar) {
        return showAsSheet(eVar, null);
    }

    public Dialog showDialog(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        return showDialog(dialog, false, onDismissListener);
    }

    public Dialog showDialog(Dialog dialog) {
        return showDialog(dialog, false, null);
    }

    public void onInsets(int i, int i2, int i3, int i4) {
    }
}
