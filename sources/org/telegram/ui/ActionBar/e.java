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
    private r21 bulletinDelegate;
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
    protected qm5 parentLayout;
    private dh0 previewDelegate;
    private boolean removingFromStack;
    protected wqb resourceProvider;
    public ArrayList<bh0> sheetsStack;
    protected eoa simpleActionBar;
    private fh0 simpleGlass;
    private ooa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = aec.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final o05 glassEngine = new o05();
    private final wqb themedColors = new ge(this, (byte) 1);
    protected gs5 mSystemInsets = gs5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new ah0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        x34 v;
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
        x34 v;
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

    public boolean W(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(bh0 bh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        lfb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = bh0Var;
            bh0Var.n(new g88(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(bh0Var);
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
                bh0 bh0Var = this.sheetsStack.get(i);
                if (bh0Var != null && bh0Var.y()) {
                    hm.B2(bh0Var.d());
                    bVar.addView(bh0Var.d());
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
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<bh0> arrayList2 = this.sheetsStack;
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
                    fd4.g(e, true);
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
                    fd4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            hm.B2(eoaVar);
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
        ooa ooaVar = this.simpleMenuOverlay;
        if (ooaVar != null && ooaVar.I) {
            if (z) {
                ooaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<bh0> arrayList = this.sheetsStack;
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
        qm5 qm5Var;
        a aVar = new a(context, getResourceProvider());
        asb.h(brb.s8, this.themedColors, aVar);
        asb.l(aVar, 3, brb.t8, this.themedColors);
        asb.a(aVar, brb.z8, this.themedColors, true);
        asb.l(aVar, 1, brb.v8, this.themedColors);
        asb.b(aVar, brb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((qm5Var = this.parentLayout) == null || !((ActionBarLayout) qm5Var).T0)) {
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
            if ((getLastSheet() instanceof sx) && getLastSheet().s()) {
                return ((sx) getLastSheet()).L;
            }
            qm5 qm5Var = this.parentLayout;
            if ((qm5Var instanceof ActionBarLayout) && ((ActionBarLayout) qm5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sx)) {
                sx sxVar = (sx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (sxVar.s()) {
                    return sxVar.L;
                }
            }
        }
        o oVar = new o(this);
        sx sxVar2 = oVar.L;
        addSheet(sxVar2);
        sy0.a(sxVar2);
        return oVar;
    }

    public lfb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        lfb lfbVar = new lfb(this);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).b) {
            lfbVar.r1 = true;
        }
        this.sheetsStack.add(lfbVar);
        updateSheetsVisibility();
        return lfbVar;
    }

    public eoa createSimpleActionBar(Context context) {
        qm5 qm5Var;
        eoa eoaVar = new eoa(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((qm5Var = this.parentLayout) == null || !((ActionBarLayout) qm5Var).T0)) {
            return eoaVar;
        }
        eoaVar.setOccupyStatusBar(false);
        return eoaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                bh0 bh0Var = this.sheetsStack.get(i);
                if (bh0Var != null && bh0Var.y()) {
                    hm.B2(bh0Var.d());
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
            fd4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = hm.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        dh0 dh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (dh0Var = this.previewDelegate) != null) {
            ((sj3) ((y89) dh0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null) {
            ((ActionBarLayout) qm5Var).t();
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
        if ((getLastSheet() instanceof sx) && getLastSheet().s()) {
            return ((sx) getLastSheet()).L;
        }
        qm5 qm5Var = this.parentLayout;
        if ((qm5Var instanceof ActionBarLayout) && ((ActionBarLayout) qm5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sx)) {
            sx sxVar = (sx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (sxVar.s()) {
                return sxVar.L;
            }
            return null;
        }
        return null;
    }

    public lm5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public fh0 getBaseSimpleGlass() {
        fh0 fh0Var = this.simpleGlass;
        if (fh0Var == null) {
            fh0 fh0Var2 = new fh0(this.glassEngine, new h6(this, (byte) 4));
            this.simpleGlass = fh0Var2;
            return fh0Var2;
        }
        return fh0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public r21 getBulletinDelegate() {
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

    public rw2 getContactsController() {
        return rw2.r(getAccountInstance().a);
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

    public sr3 getDownloadController() {
        return sr3.q(getAccountInstance().a);
    }

    public su3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return su3.b;
        }
        return su3.a;
    }

    public ad4 getFileLoader() {
        return ad4.G(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && qm5Var.getFragmentStack().size() > i + 1) {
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
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) qm5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public bh0 getLastSheet() {
        ArrayList<bh0> arrayList = this.sheetsStack;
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

    public lfb getLastStoryViewer() {
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof lfb) && this.sheetsStack.get(size).s()) {
                    return (lfb) this.sheetsStack.get(size);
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

    public u99 getListViewForSimpleGlass() {
        return null;
    }

    public hf6 getLocationController() {
        return hf6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public iu6 getMediaDataController() {
        return iu6.d0(getAccountInstance().a);
    }

    public ye7 getMessagesController() {
        return ye7.t1(getAccountInstance().a);
    }

    public nh7 getMessagesStorage() {
        return nh7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = brb.v0(brb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                bh0 bh0Var = this.sheetsStack.get(i);
                if (bh0Var.y()) {
                    v0 = bh0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public op7 getNotificationCenter() {
        return op7.f(getAccountInstance().a);
    }

    public nr7 getNotificationsController() {
        return nr7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public lfb getOrCreateStoryViewer(int i) {
        lfb lfbVar;
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        lfb lfbVar2 = null;
        if (!arrayList.isEmpty() && (b10.g(1, this.sheetsStack) instanceof lfb)) {
            lfbVar = (lfb) b10.g(1, this.sheetsStack);
        } else {
            lfbVar = null;
        }
        if (lfbVar != null && lfbVar.h != i) {
            lfbVar.o(true);
            removeSheet(lfbVar);
        } else {
            lfbVar2 = lfbVar;
        }
        if (lfbVar2 == null) {
            lfb lfbVar3 = new lfb(this);
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && ((ActionBarLayout) qm5Var).b) {
                lfbVar3.r1 = true;
            }
            this.sheetsStack.add(lfbVar3);
            updateSheetsVisibility();
            return lfbVar3;
        }
        return lfbVar2;
    }

    public Activity getParentActivity() {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null) {
            return qm5Var.getParentActivity();
        }
        return null;
    }

    public qm5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public wqb getResourceProvider() {
        return this.resourceProvider;
    }

    public g1a getScrollViewForSimpleGlass() {
        return null;
    }

    public p0a getSecretChatHelper() {
        return p0a.i(getAccountInstance().a);
    }

    public jaa getSendMessagesHelper() {
        return jaa.B(getAccountInstance().a);
    }

    public eoa getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public ooa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            eoa eoaVar = this.simpleActionBar;
            if (eoaVar != null && (eoaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        ooa ooaVar = this.simpleMenuOverlay;
        if (ooaVar == null || ooaVar.getParent() != viewGroup) {
            ooa ooaVar2 = this.simpleMenuOverlay;
            if (ooaVar2 != null) {
                ooaVar2.a(false);
                hm.B2(this.simpleMenuOverlay);
            }
            ooa ooaVar3 = new ooa(viewGroup.getContext());
            this.simpleMenuOverlay = ooaVar3;
            viewGroup.addView(ooaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<csb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return brb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return brb.P0(str);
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
        return brb.T0(str);
    }

    public aec getUserConfig() {
        return aec.h(getAccountInstance().a);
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
        ArrayList<bh0> arrayList = this.sheetsStack;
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
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && qm5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || brb.B0().o()) {
                wqb resourceProvider = getResourceProvider();
                int i = brb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.z()) {
                    i = brb.w8;
                } else if (this.simpleActionBar != null) {
                    i = brb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.f(i);
                } else {
                    w0 = brb.w0(null, i, true);
                }
                if (co2.h(w0) <= 0.699999988079071d) {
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
                bh0 bh0Var = this.sheetsStack.get(i);
                if ((bh0Var instanceof lfb) && view == ((lfb) bh0Var).s) {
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
                eoa eoaVar = this.simpleActionBar;
                if (eoaVar != null) {
                    title = eoaVar.getTitle();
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
            fd4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.T();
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
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !hm.O1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (brb.w0(null, brb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            hm.k3(parentActivity, z);
        }
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                bh0 bh0Var = this.sheetsStack.get(size);
                bh0Var.b(false);
                bh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public t5d onInsetsInternal(View view, t5d t5dVar) {
        int i;
        int i2 = 0;
        gs5 H0 = hm.H0(t5dVar, false);
        this.mSystemInsets = H0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            eoa eoaVar = this.simpleActionBar;
            if (eoaVar != null && eoaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, hm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            fh0.g(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < hm.L(40.0f)) {
                i2 = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i2);
        }
        int i3 = H0.a;
        int i4 = H0.b;
        int i5 = H0.c;
        int i6 = H0.d;
        this.bottomInset = i6;
        onInsets(i3, i4, i5, i6);
        return t5d.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.T();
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
        ooa ooaVar = this.simpleMenuOverlay;
        if (ooaVar != null) {
            ooaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            lfb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            kfb kfbVar = lastStoryViewer.A0;
            if (kfbVar != null) {
                kfbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!ac6.a(lastStoryViewer.B0)) {
                xb6 xb6Var = lastStoryViewer.E0;
                if (xb6Var != null) {
                    xb6Var.e(0L, null);
                }
                wb6 wb6Var = lastStoryViewer.B0;
                if (wb6Var != null) {
                    if (wb6Var.n) {
                        wb6Var.d();
                    } else {
                        wb6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            d9b d9bVar = lastStoryViewer.u1;
            if (d9bVar != null) {
                d9bVar.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.T();
        }
        if (getLastStoryViewer() != null) {
            lfb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().c1(false);
            }
            d9b d9bVar = lastStoryViewer.u1;
            if (d9bVar != null) {
                d9bVar.a(false);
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
        u99 u99Var;
        int i;
        View createView = createView(context);
        u99 listViewForSimpleGlass = getListViewForSimpleGlass();
        g1a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            u99Var = listViewForSimpleGlass;
        } else {
            u99Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = u99Var;
        if (u99Var != null && (createView instanceof FrameLayout)) {
            fh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.h((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                wqb wqbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new eh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                o05 o05Var = baseSimpleGlass.a;
                o05Var.getClass();
                scrollViewForSimpleGlass.M.add(new i05(o05Var, scrollViewForSimpleGlass));
                j05 j05Var = new j05(o05Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(j05Var)) {
                    scrollViewForSimpleGlass.K.add(j05Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.j(frameLayout, view, wqbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.a(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            eoa eoaVar = this.simpleActionBar;
            if (eoaVar != null && eoaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, hm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            fh0.g(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.b(view2));
                FrameLayout.LayoutParams e = dve.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        qm5 qm5Var;
        if (allowPresentFragment() && (qm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) qm5Var;
            actionBarLayout.getClass();
            nm5 nm5Var = new nm5(eVar);
            nm5Var.b = z;
            nm5Var.c = z2;
            nm5Var.d = true;
            nm5Var.e = false;
            nm5Var.f = null;
            if (actionBarLayout.R(nm5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        qm5 qm5Var;
        if (allowPresentFragment() && (qm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) qm5Var;
            actionBarLayout.getClass();
            nm5 nm5Var = new nm5(eVar);
            nm5Var.e = true;
            if (actionBarLayout.R(nm5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        qm5 qm5Var;
        if (allowPresentFragment() && (qm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) qm5Var;
            actionBarLayout.getClass();
            nm5 nm5Var = new nm5(eVar);
            nm5Var.e = true;
            nm5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(nm5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        qm5 qm5Var;
        if (!this.isFinished && (qm5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) qm5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(bh0 bh0Var) {
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(bh0Var);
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
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) qm5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                hm.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(r21 r21Var) {
        this.bulletinDelegate = r21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            okb.g("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null) {
            qm5Var.setFragmentPanTranslationOffset(i);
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
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                bh0 bh0Var = this.sheetsStack.get(i2);
                if (bh0Var != null) {
                    bh0Var.g(i);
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
            if (hm.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            hm.h3(parentActivity, z);
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null) {
                qm5Var.setNavigationBarColor(i);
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
            o05 o05Var = this.glassEngine;
            RectF rectF2 = o05Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    o05Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                o05Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(qm5 qm5Var) {
        boolean z;
        qm5 qm5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != qm5Var) {
            this.parentLayout = qm5Var;
            if (qm5Var != null && ((ActionBarLayout) qm5Var).f) {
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
                        fd4.g(e, true);
                    }
                }
                qm5 qm5Var3 = this.parentLayout;
                if (qm5Var3 != null && qm5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                qm5 qm5Var4 = this.parentLayout;
                if (qm5Var4 != null && qm5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (qm5Var2 = this.parentLayout) != null && qm5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                hm.B2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    eoa createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new yg0(this, (byte) 0));
                    return;
                }
                return;
            }
            qm5 qm5Var5 = this.parentLayout;
            if (qm5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(qm5Var5.getView().getContext());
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

    public void setPreviewDelegate(dh0 dh0Var) {
        this.previewDelegate = dh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(wqb wqbVar) {
        this.resourceProvider = wqbVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.P(str, i, runnable);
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

    public void setupBulletinGlass(v31 v31Var) {
        float f;
        z21 z21Var = v31Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && z21Var != null && z21Var.canHaveGlassBackground()) {
            final jm0 c = this.simpleGlass.c.c(z21Var, null, false);
            c.q(swd.c(getResourceProvider()));
            if (v31Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(hm.L(f));
            z21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    o05 o05Var = e.this.glassEngine;
                    ArrayList arrayList = o05Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((n05) arrayList.get(size)).b == c && ((n05) arrayList.remove(size)).i) {
                            o05Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public qm5[] showAsSheet(e eVar, ch0 ch0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        qm5[] qm5VarArr = {new km5(getParentActivity(), new zg0(r7, (byte) 0))};
        qm5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(qm5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), ch0Var, qm5VarArr, eVar, r7);
        my0[] my0VarArr = {dVar};
        if (ch0Var != null) {
            dVar.s0(false);
            my0VarArr[0].V0 = ch0Var.a;
        }
        my0 my0Var = my0VarArr[0];
        eVar.parentDialog = my0Var;
        my0Var.S0 = true;
        my0Var.show();
        return qm5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        qm5 qm5Var;
        if (dialog != null && (qm5Var = this.parentLayout) != null && !((ActionBarLayout) qm5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<bh0> arrayList = this.sheetsStack;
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
                    fd4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new hg(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && (activity = (actionBarLayout = (ActionBarLayout) qm5Var).R0) != null) {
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
                bh0 bh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                bh0Var.b(z);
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
        qm5 qm5Var;
        if (this.isFinished || (qm5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) qm5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        qm5 qm5Var;
        return allowPresentFragment() && (qm5Var = this.parentLayout) != null && ((ActionBarLayout) qm5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        qm5 qm5Var;
        return allowPresentFragment() && (qm5Var = this.parentLayout) != null && ((ActionBarLayout) qm5Var).S(eVar);
    }

    public boolean presentFragment(nm5 nm5Var) {
        qm5 qm5Var;
        return allowPresentFragment() && (qm5Var = this.parentLayout) != null && ((ActionBarLayout) qm5Var).R(nm5Var);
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

    public lfb getOrCreateStoryViewer() {
        ArrayList<bh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        lfb lfbVar = (arrayList.isEmpty() || !(b10.g(1, this.sheetsStack) instanceof lfb)) ? null : (lfb) b10.g(1, this.sheetsStack);
        if (lfbVar == null) {
            lfbVar = new lfb(this);
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && ((ActionBarLayout) qm5Var).b) {
                lfbVar.r1 = true;
            }
            this.sheetsStack.add(lfbVar);
            updateSheetsVisibility();
        }
        return lfbVar;
    }

    public qm5[] showAsSheet(e eVar) {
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
