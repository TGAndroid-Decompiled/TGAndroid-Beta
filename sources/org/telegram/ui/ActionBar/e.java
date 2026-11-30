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
    private s11 bulletinDelegate;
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
    protected zm5 parentLayout;
    private cg0 previewDelegate;
    private boolean removingFromStack;
    protected trb resourceProvider;
    public ArrayList<ag0> sheetsStack;
    protected cpa simpleActionBar;
    private eg0 simpleGlass;
    private mpa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = wec.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final n05 glassEngine = new n05();
    private final trb themedColors = new gd(this, (byte) 1);
    protected os5 mSystemInsets = os5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new zf0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        e34 v;
        if (eVar != null) {
            if (!eVar.hasShownFullyVisibleSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownFullyVisibleSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean hasSheets(e eVar) {
        e34 v;
        if (eVar != null) {
            if (!eVar.hasShownSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean V(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(ag0 ag0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        jgb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = ag0Var;
            ag0Var.n(new c98(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(ag0Var);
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
                ag0 ag0Var = this.sheetsStack.get(i);
                if (ag0Var != null && ag0Var.y()) {
                    hl.C2(ag0Var.d());
                    bVar.addView(ag0Var.d());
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
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<ag0> arrayList2 = this.sheetsStack;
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
                    ed4.g(e, true);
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
                    ed4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            hl.C2(cpaVar);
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
        mpa mpaVar = this.simpleMenuOverlay;
        if (mpaVar != null && mpaVar.I) {
            if (z) {
                mpaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<ag0> arrayList = this.sheetsStack;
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
        zm5 zm5Var;
        a aVar = new a(context, getResourceProvider());
        vsb.h(xrb.s8, this.themedColors, aVar);
        vsb.l(aVar, 3, xrb.t8, this.themedColors);
        vsb.a(aVar, xrb.z8, this.themedColors, true);
        vsb.l(aVar, 1, xrb.v8, this.themedColors);
        vsb.b(aVar, xrb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((zm5Var = this.parentLayout) == null || !((ActionBarLayout) zm5Var).T0)) {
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
            if ((getLastSheet() instanceof sw) && getLastSheet().s()) {
                return ((sw) getLastSheet()).L;
            }
            zm5 zm5Var = this.parentLayout;
            if ((zm5Var instanceof ActionBarLayout) && ((ActionBarLayout) zm5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sw)) {
                sw swVar = (sw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (swVar.s()) {
                    return swVar.L;
                }
            }
        }
        o oVar = new o(this);
        sw swVar2 = oVar.L;
        addSheet(swVar2);
        tx0.a(swVar2);
        return oVar;
    }

    public jgb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        jgb jgbVar = new jgb(this);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).b) {
            jgbVar.r1 = true;
        }
        this.sheetsStack.add(jgbVar);
        updateSheetsVisibility();
        return jgbVar;
    }

    public cpa createSimpleActionBar(Context context) {
        zm5 zm5Var;
        cpa cpaVar = new cpa(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((zm5Var = this.parentLayout) == null || !((ActionBarLayout) zm5Var).T0)) {
            return cpaVar;
        }
        cpaVar.setOccupyStatusBar(false);
        return cpaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                ag0 ag0Var = this.sheetsStack.get(i);
                if (ag0Var != null && ag0Var.y()) {
                    hl.C2(ag0Var.d());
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
            ed4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = hl.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        cg0 cg0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (cg0Var = this.previewDelegate) != null) {
            ((xi3) ((pi9) cg0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null) {
            ((ActionBarLayout) zm5Var).t();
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
        if ((getLastSheet() instanceof sw) && getLastSheet().s()) {
            return ((sw) getLastSheet()).L;
        }
        zm5 zm5Var = this.parentLayout;
        if ((zm5Var instanceof ActionBarLayout) && ((ActionBarLayout) zm5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sw)) {
            sw swVar = (sw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (swVar.s()) {
                return swVar.L;
            }
            return null;
        }
        return null;
    }

    public um5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public eg0 getBaseSimpleGlass() {
        eg0 eg0Var = this.simpleGlass;
        if (eg0Var == null) {
            eg0 eg0Var2 = new eg0(this.glassEngine, new h6(this, (byte) 4));
            this.simpleGlass = eg0Var2;
            return eg0Var2;
        }
        return eg0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public s11 getBulletinDelegate() {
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

    public wv2 getContactsController() {
        return wv2.r(getAccountInstance().a);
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

    public yq3 getDownloadController() {
        return yq3.q(getAccountInstance().a);
    }

    public xt3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return xt3.b;
        }
        return xt3.a;
    }

    public zc4 getFileLoader() {
        return zc4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && zm5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public gx4 getGiftAuctionsController() {
        return gx4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zm5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ag0 getLastSheet() {
        ArrayList<ag0> arrayList = this.sheetsStack;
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

    public jgb getLastStoryViewer() {
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof jgb) && this.sheetsStack.get(size).s()) {
                    return (jgb) this.sheetsStack.get(size);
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

    public ra9 getListViewForSimpleGlass() {
        return null;
    }

    public rf6 getLocationController() {
        return rf6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public qu6 getMediaDataController() {
        return qu6.d0(getAccountInstance().a);
    }

    public ef7 getMessagesController() {
        return ef7.s1(getAccountInstance().a);
    }

    public uh7 getMessagesStorage() {
        return uh7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = xrb.v0(xrb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                ag0 ag0Var = this.sheetsStack.get(i);
                if (ag0Var.y()) {
                    v0 = ag0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public lq7 getNotificationCenter() {
        return lq7.f(getAccountInstance().a);
    }

    public ls7 getNotificationsController() {
        return ls7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public jgb getOrCreateStoryViewer(int i) {
        jgb jgbVar;
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        jgb jgbVar2 = null;
        if (!arrayList.isEmpty() && (b00.g(1, this.sheetsStack) instanceof jgb)) {
            jgbVar = (jgb) b00.g(1, this.sheetsStack);
        } else {
            jgbVar = null;
        }
        if (jgbVar != null && jgbVar.h != i) {
            jgbVar.o(true);
            removeSheet(jgbVar);
        } else {
            jgbVar2 = jgbVar;
        }
        if (jgbVar2 == null) {
            jgb jgbVar3 = new jgb(this);
            zm5 zm5Var = this.parentLayout;
            if (zm5Var != null && ((ActionBarLayout) zm5Var).b) {
                jgbVar3.r1 = true;
            }
            this.sheetsStack.add(jgbVar3);
            updateSheetsVisibility();
            return jgbVar3;
        }
        return jgbVar2;
    }

    public Activity getParentActivity() {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null) {
            return zm5Var.getParentActivity();
        }
        return null;
    }

    public zm5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public trb getResourceProvider() {
        return this.resourceProvider;
    }

    public f2a getScrollViewForSimpleGlass() {
        return null;
    }

    public o1a getSecretChatHelper() {
        return o1a.i(getAccountInstance().a);
    }

    public kba getSendMessagesHelper() {
        return kba.B(getAccountInstance().a);
    }

    public cpa getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public mpa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            cpa cpaVar = this.simpleActionBar;
            if (cpaVar != null && (cpaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        mpa mpaVar = this.simpleMenuOverlay;
        if (mpaVar == null || mpaVar.getParent() != viewGroup) {
            mpa mpaVar2 = this.simpleMenuOverlay;
            if (mpaVar2 != null) {
                mpaVar2.a(false);
                hl.C2(this.simpleMenuOverlay);
            }
            mpa mpaVar3 = new mpa(viewGroup.getContext());
            this.simpleMenuOverlay = mpaVar3;
            viewGroup.addView(mpaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<xsb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return xrb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return xrb.P0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().d(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return xrb.T0(str);
    }

    public wec getUserConfig() {
        return wec.h(getAccountInstance().a);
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
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).i()) {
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
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && zm5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || xrb.B0().o()) {
                trb resourceProvider = getResourceProvider();
                int i = xrb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.y()) {
                    i = xrb.w8;
                } else if (this.simpleActionBar != null) {
                    i = xrb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.f(i);
                } else {
                    w0 = xrb.w0(null, i, true);
                }
                if (fn2.h(w0) <= 0.699999988079071d) {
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
                ag0 ag0Var = this.sheetsStack.get(i);
                if ((ag0Var instanceof jgb) && view == ((jgb) ag0Var).s) {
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
                cpa cpaVar = this.simpleActionBar;
                if (cpaVar != null) {
                    title = cpaVar.getTitle();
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
            ed4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.S();
            r6 r6Var = aVar.F;
            if (r6Var != null) {
                int childCount = r6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = r6Var.getChildAt(i);
                    if (childAt instanceof r7) {
                        ((r7) childAt).p();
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
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !hl.P1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (xrb.w0(null, xrb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            hl.l3(parentActivity, z);
        }
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ag0 ag0Var = this.sheetsStack.get(size);
                ag0Var.b(false);
                ag0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public a7d onInsetsInternal(View view, a7d a7dVar) {
        int i;
        int i2 = 0;
        os5 I0 = hl.I0(a7dVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            cpa cpaVar = this.simpleActionBar;
            if (cpaVar != null && cpaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, hl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            eg0.g(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < hl.M(40.0f)) {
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
        return a7d.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.S();
            r6 r6Var = aVar.F;
            if (r6Var != null) {
                int childCount = r6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = r6Var.getChildAt(i);
                    if (childAt instanceof r7) {
                        ((r7) childAt).p();
                    }
                }
            }
        }
        mpa mpaVar = this.simpleMenuOverlay;
        if (mpaVar != null) {
            mpaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            jgb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            igb igbVar = lastStoryViewer.A0;
            if (igbVar != null) {
                igbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!jc6.a(lastStoryViewer.B0)) {
                gc6 gc6Var = lastStoryViewer.E0;
                if (gc6Var != null) {
                    gc6Var.e(0L, null);
                }
                fc6 fc6Var = lastStoryViewer.B0;
                if (fc6Var != null) {
                    if (fc6Var.n) {
                        fc6Var.d();
                    } else {
                        fc6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            ii9 ii9Var = lastStoryViewer.u1;
            if (ii9Var != null) {
                ii9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.S();
        }
        if (getLastStoryViewer() != null) {
            jgb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().c1(false);
            }
            ii9 ii9Var = lastStoryViewer.u1;
            if (ii9Var != null) {
                ii9Var.a(false);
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
        ra9 ra9Var;
        int i;
        View createView = createView(context);
        ra9 listViewForSimpleGlass = getListViewForSimpleGlass();
        f2a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            ra9Var = listViewForSimpleGlass;
        } else {
            ra9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = ra9Var;
        if (ra9Var != null && (createView instanceof FrameLayout)) {
            eg0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.h((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                trb trbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new dg0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                n05 n05Var = baseSimpleGlass.a;
                n05Var.getClass();
                scrollViewForSimpleGlass.M.add(new h05(n05Var, scrollViewForSimpleGlass));
                i05 i05Var = new i05(n05Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(i05Var)) {
                    scrollViewForSimpleGlass.K.add(i05Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.j(frameLayout, view, trbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.a(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            cpa cpaVar = this.simpleActionBar;
            if (cpaVar != null && cpaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, hl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            eg0.g(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.b(view2));
                FrameLayout.LayoutParams e = rwe.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        zm5 zm5Var;
        if (allowPresentFragment() && (zm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zm5Var;
            actionBarLayout.getClass();
            wm5 wm5Var = new wm5(eVar);
            wm5Var.b = z;
            wm5Var.c = z2;
            wm5Var.d = true;
            wm5Var.e = false;
            wm5Var.f = null;
            if (actionBarLayout.R(wm5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        zm5 zm5Var;
        if (allowPresentFragment() && (zm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zm5Var;
            actionBarLayout.getClass();
            wm5 wm5Var = new wm5(eVar);
            wm5Var.e = true;
            if (actionBarLayout.R(wm5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        zm5 zm5Var;
        if (allowPresentFragment() && (zm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zm5Var;
            actionBarLayout.getClass();
            wm5 wm5Var = new wm5(eVar);
            wm5Var.e = true;
            wm5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(wm5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        zm5 zm5Var;
        if (!this.isFinished && (zm5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) zm5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(ag0 ag0Var) {
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(ag0Var);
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
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zm5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                hl.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(s11 s11Var) {
        this.bulletinDelegate = s11Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            llb.g("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null) {
            zm5Var.setFragmentPanTranslationOffset(i);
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
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                ag0 ag0Var = this.sheetsStack.get(i2);
                if (ag0Var != null) {
                    ag0Var.g(i);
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
            if (hl.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            hl.i3(parentActivity, z);
            zm5 zm5Var = this.parentLayout;
            if (zm5Var != null) {
                zm5Var.setNavigationBarColor(i);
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
            n05 n05Var = this.glassEngine;
            RectF rectF2 = n05Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    n05Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                n05Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(zm5 zm5Var) {
        boolean z;
        zm5 zm5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != zm5Var) {
            this.parentLayout = zm5Var;
            if (zm5Var != null && ((ActionBarLayout) zm5Var).f) {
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
                        ed4.g(e, true);
                    }
                }
                zm5 zm5Var3 = this.parentLayout;
                if (zm5Var3 != null && zm5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                zm5 zm5Var4 = this.parentLayout;
                if (zm5Var4 != null && zm5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (zm5Var2 = this.parentLayout) != null && zm5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                hl.C2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    cpa createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new yf0(this, (byte) 0));
                    return;
                }
                return;
            }
            zm5 zm5Var5 = this.parentLayout;
            if (zm5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(zm5Var5.getView().getContext());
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

    public void setPreviewDelegate(cg0 cg0Var) {
        this.previewDelegate = cg0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(trb trbVar) {
        this.resourceProvider = trbVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.O(str, i, runnable);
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

    public void setupBulletinGlass(w21 w21Var) {
        float f;
        a21 a21Var = w21Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && a21Var != null && a21Var.canHaveGlassBackground()) {
            final jl0 c = this.simpleGlass.c.c(a21Var, null, false);
            c.q(cyd.c(getResourceProvider()));
            if (w21Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(hl.M(f));
            a21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    n05 n05Var = e.this.glassEngine;
                    ArrayList arrayList = n05Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((m05) arrayList.get(size)).b == c && ((m05) arrayList.remove(size)).i) {
                            n05Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public zm5[] showAsSheet(e eVar, bg0 bg0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        zm5[] zm5VarArr = {new tm5(getParentActivity(), new m0(r7, (byte) 28))};
        zm5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(zm5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), bg0Var, zm5VarArr, eVar, r7);
        nx0[] nx0VarArr = {dVar};
        if (bg0Var != null) {
            dVar.s0(false);
            nx0VarArr[0].V0 = bg0Var.a;
        }
        nx0 nx0Var = nx0VarArr[0];
        eVar.parentDialog = nx0Var;
        nx0Var.S0 = true;
        nx0Var.show();
        return zm5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        zm5 zm5Var;
        if (dialog != null && (zm5Var = this.parentLayout) != null && !((ActionBarLayout) zm5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<ag0> arrayList = this.sheetsStack;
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
                    ed4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new gf(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && (activity = (actionBarLayout = (ActionBarLayout) zm5Var).R0) != null) {
            if (actionBarLayout.a0) {
                AnimatorSet animatorSet = actionBarLayout.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.L = null;
                }
                if (actionBarLayout.F0 != null) {
                    actionBarLayout.I();
                } else if (actionBarLayout.G0 != null) {
                    actionBarLayout.L();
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
                ag0 ag0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                ag0Var.b(z);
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
        zm5 zm5Var;
        if (this.isFinished || (zm5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) zm5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        zm5 zm5Var;
        return allowPresentFragment() && (zm5Var = this.parentLayout) != null && ((ActionBarLayout) zm5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        zm5 zm5Var;
        return allowPresentFragment() && (zm5Var = this.parentLayout) != null && ((ActionBarLayout) zm5Var).S(eVar);
    }

    public boolean presentFragment(wm5 wm5Var) {
        zm5 zm5Var;
        return allowPresentFragment() && (zm5Var = this.parentLayout) != null && ((ActionBarLayout) zm5Var).R(wm5Var);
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

    public jgb getOrCreateStoryViewer() {
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        jgb jgbVar = (arrayList.isEmpty() || !(b00.g(1, this.sheetsStack) instanceof jgb)) ? null : (jgb) b00.g(1, this.sheetsStack);
        if (jgbVar == null) {
            jgbVar = new jgb(this);
            zm5 zm5Var = this.parentLayout;
            if (zm5Var != null && ((ActionBarLayout) zm5Var).b) {
                jgbVar.r1 = true;
            }
            this.sheetsStack.add(jgbVar);
            updateSheetsVisibility();
        }
        return jgbVar;
    }

    public zm5[] showAsSheet(e eVar) {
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
