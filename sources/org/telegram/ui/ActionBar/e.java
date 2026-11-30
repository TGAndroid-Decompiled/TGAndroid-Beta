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
    protected vl5 parentLayout;
    private cg0 previewDelegate;
    private boolean removingFromStack;
    protected kqb resourceProvider;
    public ArrayList<ag0> sheetsStack;
    protected vna simpleActionBar;
    private eg0 simpleGlass;
    private foa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = pdc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final sz4 glassEngine = new sz4();
    private final kqb themedColors = new fd(this, (byte) 1);
    protected lr5 mSystemInsets = lr5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new zf0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        b34 v;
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
        b34 v;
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
        cfb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = ag0Var;
            ag0Var.n(new v78(lastStoryViewer, (byte) 3));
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
                if (ag0Var != null && ag0Var.z()) {
                    gl.C2(ag0Var.d());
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
                    yc4.g(e, true);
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
                    yc4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            gl.C2(vnaVar);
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
        foa foaVar = this.simpleMenuOverlay;
        if (foaVar != null && foaVar.I) {
            if (z) {
                foaVar.a(true);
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
        vl5 vl5Var;
        a aVar = new a(context, getResourceProvider());
        nrb.h(pqb.s8, this.themedColors, aVar);
        nrb.l(aVar, 3, pqb.t8, this.themedColors);
        nrb.a(aVar, pqb.z8, this.themedColors, true);
        nrb.l(aVar, 1, pqb.v8, this.themedColors);
        nrb.b(aVar, pqb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((vl5Var = this.parentLayout) == null || !((ActionBarLayout) vl5Var).T0)) {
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
            vl5 vl5Var = this.parentLayout;
            if ((vl5Var instanceof ActionBarLayout) && ((ActionBarLayout) vl5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sw)) {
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

    public cfb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        cfb cfbVar = new cfb(this);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).b) {
            cfbVar.r1 = true;
        }
        this.sheetsStack.add(cfbVar);
        updateSheetsVisibility();
        return cfbVar;
    }

    public vna createSimpleActionBar(Context context) {
        vl5 vl5Var;
        vna vnaVar = new vna(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((vl5Var = this.parentLayout) == null || !((ActionBarLayout) vl5Var).T0)) {
            return vnaVar;
        }
        vnaVar.setOccupyStatusBar(false);
        return vnaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                ag0 ag0Var = this.sheetsStack.get(i);
                if (ag0Var != null && ag0Var.z()) {
                    gl.C2(ag0Var.d());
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
            yc4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = gl.a;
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
            ((ui3) ((ud9) cg0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null) {
            ((ActionBarLayout) vl5Var).t();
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
        vl5 vl5Var = this.parentLayout;
        if ((vl5Var instanceof ActionBarLayout) && ((ActionBarLayout) vl5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sw)) {
            sw swVar = (sw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (swVar.s()) {
                return swVar.L;
            }
            return null;
        }
        return null;
    }

    public ql5 getBackButtonState() {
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

    public uv2 getContactsController() {
        return uv2.r(getAccountInstance().a);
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

    public vq3 getDownloadController() {
        return vq3.q(getAccountInstance().a);
    }

    public tt3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return tt3.b;
        }
        return tt3.a;
    }

    public tc4 getFileLoader() {
        return tc4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && vl5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public lw4 getGiftAuctionsController() {
        return lw4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) vl5Var;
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

    public cfb getLastStoryViewer() {
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof cfb) && this.sheetsStack.get(size).s()) {
                    return (cfb) this.sheetsStack.get(size);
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

    public l99 getListViewForSimpleGlass() {
        return null;
    }

    public me6 getLocationController() {
        return me6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public ot6 getMediaDataController() {
        return ot6.d0(getAccountInstance().a);
    }

    public ce7 getMessagesController() {
        return ce7.s1(getAccountInstance().a);
    }

    public rg7 getMessagesStorage() {
        return rg7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = pqb.v0(pqb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                ag0 ag0Var = this.sheetsStack.get(i);
                if (ag0Var.z()) {
                    v0 = ag0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public ep7 getNotificationCenter() {
        return ep7.f(getAccountInstance().a);
    }

    public dr7 getNotificationsController() {
        return dr7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public cfb getOrCreateStoryViewer(int i) {
        cfb cfbVar;
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        cfb cfbVar2 = null;
        if (!arrayList.isEmpty() && (b00.g(1, this.sheetsStack) instanceof cfb)) {
            cfbVar = (cfb) b00.g(1, this.sheetsStack);
        } else {
            cfbVar = null;
        }
        if (cfbVar != null && cfbVar.h != i) {
            cfbVar.o(true);
            removeSheet(cfbVar);
        } else {
            cfbVar2 = cfbVar;
        }
        if (cfbVar2 == null) {
            cfb cfbVar3 = new cfb(this);
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null && ((ActionBarLayout) vl5Var).b) {
                cfbVar3.r1 = true;
            }
            this.sheetsStack.add(cfbVar3);
            updateSheetsVisibility();
            return cfbVar3;
        }
        return cfbVar2;
    }

    public Activity getParentActivity() {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null) {
            return vl5Var.getParentActivity();
        }
        return null;
    }

    public vl5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public kqb getResourceProvider() {
        return this.resourceProvider;
    }

    public y0a getScrollViewForSimpleGlass() {
        return null;
    }

    public h0a getSecretChatHelper() {
        return h0a.i(getAccountInstance().a);
    }

    public eaa getSendMessagesHelper() {
        return eaa.B(getAccountInstance().a);
    }

    public vna getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public foa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            vna vnaVar = this.simpleActionBar;
            if (vnaVar != null && (vnaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        foa foaVar = this.simpleMenuOverlay;
        if (foaVar == null || foaVar.getParent() != viewGroup) {
            foa foaVar2 = this.simpleMenuOverlay;
            if (foaVar2 != null) {
                foaVar2.a(false);
                gl.C2(this.simpleMenuOverlay);
            }
            foa foaVar3 = new foa(viewGroup.getContext());
            this.simpleMenuOverlay = foaVar3;
            viewGroup.addView(foaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<prb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return pqb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return pqb.P0(str);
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
        return pqb.T0(str);
    }

    public pdc getUserConfig() {
        return pdc.h(getAccountInstance().a);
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
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && vl5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || pqb.B0().o()) {
                kqb resourceProvider = getResourceProvider();
                int i = pqb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.z()) {
                    i = pqb.w8;
                } else if (this.simpleActionBar != null) {
                    i = pqb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.f(i);
                } else {
                    w0 = pqb.w0(null, i, true);
                }
                if (en2.h(w0) <= 0.699999988079071d) {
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
                if ((ag0Var instanceof cfb) && view == ((cfb) ag0Var).s) {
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
                vna vnaVar = this.simpleActionBar;
                if (vnaVar != null) {
                    title = vnaVar.getTitle();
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
            yc4.g(e, true);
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
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !gl.P1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (pqb.w0(null, pqb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            gl.l3(parentActivity, z);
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

    public i5d onInsetsInternal(View view, i5d i5dVar) {
        int i;
        int i2 = 0;
        lr5 I0 = gl.I0(i5dVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            vna vnaVar = this.simpleActionBar;
            if (vnaVar != null && vnaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, gl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            eg0.g(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < gl.M(40.0f)) {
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
        return i5d.b;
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
        foa foaVar = this.simpleMenuOverlay;
        if (foaVar != null) {
            foaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            cfb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            bfb bfbVar = lastStoryViewer.A0;
            if (bfbVar != null) {
                bfbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!eb6.a(lastStoryViewer.B0)) {
                bb6 bb6Var = lastStoryViewer.E0;
                if (bb6Var != null) {
                    bb6Var.e(0L, null);
                }
                ab6 ab6Var = lastStoryViewer.B0;
                if (ab6Var != null) {
                    if (ab6Var.n) {
                        ab6Var.d();
                    } else {
                        ab6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            bh9 bh9Var = lastStoryViewer.u1;
            if (bh9Var != null) {
                bh9Var.b();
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
            cfb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().c1(false);
            }
            bh9 bh9Var = lastStoryViewer.u1;
            if (bh9Var != null) {
                bh9Var.a(false);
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
        l99 l99Var;
        int i;
        View createView = createView(context);
        l99 listViewForSimpleGlass = getListViewForSimpleGlass();
        y0a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            l99Var = listViewForSimpleGlass;
        } else {
            l99Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = l99Var;
        if (l99Var != null && (createView instanceof FrameLayout)) {
            eg0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.h((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                kqb kqbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new dg0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                sz4 sz4Var = baseSimpleGlass.a;
                sz4Var.getClass();
                scrollViewForSimpleGlass.M.add(new mz4(sz4Var, scrollViewForSimpleGlass));
                nz4 nz4Var = new nz4(sz4Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(nz4Var)) {
                    scrollViewForSimpleGlass.K.add(nz4Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.j(frameLayout, view, kqbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.a(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            vna vnaVar = this.simpleActionBar;
            if (vnaVar != null && vnaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, gl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            eg0.g(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.b(view2));
                FrameLayout.LayoutParams e = que.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        vl5 vl5Var;
        if (allowPresentFragment() && (vl5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) vl5Var;
            actionBarLayout.getClass();
            sl5 sl5Var = new sl5(eVar);
            sl5Var.b = z;
            sl5Var.c = z2;
            sl5Var.d = true;
            sl5Var.e = false;
            sl5Var.f = null;
            if (actionBarLayout.R(sl5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        vl5 vl5Var;
        if (allowPresentFragment() && (vl5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) vl5Var;
            actionBarLayout.getClass();
            sl5 sl5Var = new sl5(eVar);
            sl5Var.e = true;
            if (actionBarLayout.R(sl5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        vl5 vl5Var;
        if (allowPresentFragment() && (vl5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) vl5Var;
            actionBarLayout.getClass();
            sl5 sl5Var = new sl5(eVar);
            sl5Var.e = true;
            sl5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(sl5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        vl5 vl5Var;
        if (!this.isFinished && (vl5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) vl5Var).c0(this, z);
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
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) vl5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                gl.r(runnable);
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
            wtb.i("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null) {
            vl5Var.setFragmentPanTranslationOffset(i);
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
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setOccupyStatusBar(!this.inPreviewMode);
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
            if (gl.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            gl.i3(parentActivity, z);
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null) {
                vl5Var.setNavigationBarColor(i);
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
            sz4 sz4Var = this.glassEngine;
            RectF rectF2 = sz4Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    sz4Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                sz4Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(vl5 vl5Var) {
        boolean z;
        vl5 vl5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != vl5Var) {
            this.parentLayout = vl5Var;
            if (vl5Var != null && ((ActionBarLayout) vl5Var).f) {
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
                        yc4.g(e, true);
                    }
                }
                vl5 vl5Var3 = this.parentLayout;
                if (vl5Var3 != null && vl5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                vl5 vl5Var4 = this.parentLayout;
                if (vl5Var4 != null && vl5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (vl5Var2 = this.parentLayout) != null && vl5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                gl.C2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    vna createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new yf0(this, (byte) 0));
                    return;
                }
                return;
            }
            vl5 vl5Var5 = this.parentLayout;
            if (vl5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(vl5Var5.getView().getContext());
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

    public void setResourceProvider(kqb kqbVar) {
        this.resourceProvider = kqbVar;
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
            c.q(awd.c(getResourceProvider()));
            if (w21Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(gl.M(f));
            a21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    sz4 sz4Var = e.this.glassEngine;
                    ArrayList arrayList = sz4Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((rz4) arrayList.get(size)).b == c && ((rz4) arrayList.remove(size)).i) {
                            sz4Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public vl5[] showAsSheet(e eVar, bg0 bg0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        vl5[] vl5VarArr = {new pl5(getParentActivity(), new m0(r7, (byte) 28))};
        vl5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(vl5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), bg0Var, vl5VarArr, eVar, r7);
        nx0[] nx0VarArr = {dVar};
        if (bg0Var != null) {
            dVar.r0(false);
            nx0VarArr[0].V0 = bg0Var.a;
        }
        nx0 nx0Var = nx0VarArr[0];
        eVar.parentDialog = nx0Var;
        nx0Var.S0 = true;
        nx0Var.show();
        return vl5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        vl5 vl5Var;
        if (dialog != null && (vl5Var = this.parentLayout) != null && !((ActionBarLayout) vl5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<ag0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).u(dialog)) {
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
                    yc4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new ff(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && (activity = (actionBarLayout = (ActionBarLayout) vl5Var).R0) != null) {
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

    public void onBottomSheetCreated() {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        vl5 vl5Var;
        if (this.isFinished || (vl5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) vl5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        vl5 vl5Var;
        return allowPresentFragment() && (vl5Var = this.parentLayout) != null && ((ActionBarLayout) vl5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        vl5 vl5Var;
        return allowPresentFragment() && (vl5Var = this.parentLayout) != null && ((ActionBarLayout) vl5Var).S(eVar);
    }

    public boolean presentFragment(sl5 sl5Var) {
        vl5 vl5Var;
        return allowPresentFragment() && (vl5Var = this.parentLayout) != null && ((ActionBarLayout) vl5Var).R(sl5Var);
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

    public cfb getOrCreateStoryViewer() {
        ArrayList<ag0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        cfb cfbVar = (arrayList.isEmpty() || !(b00.g(1, this.sheetsStack) instanceof cfb)) ? null : (cfb) b00.g(1, this.sheetsStack);
        if (cfbVar == null) {
            cfbVar = new cfb(this);
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null && ((ActionBarLayout) vl5Var).b) {
                cfbVar.r1 = true;
            }
            this.sheetsStack.add(cfbVar);
            updateSheetsVisibility();
        }
        return cfbVar;
    }

    public vl5[] showAsSheet(e eVar) {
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
