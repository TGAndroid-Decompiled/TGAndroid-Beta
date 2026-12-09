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
    protected jq5 parentLayout;
    private kh0 previewDelegate;
    private boolean removingFromStack;
    protected iwb resourceProvider;
    public ArrayList<ih0> sheetsStack;
    protected xta simpleActionBar;
    private nh0 simpleGlass;
    private gua simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = njc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final y35 glassEngine = new y35();
    private final iwb themedColors = new zd(this, (byte) 1);
    protected yv5 mSystemInsets = yv5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new hh0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        e54 v;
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
        e54 v;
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

    public boolean X(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(ih0 ih0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        zkb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = ih0Var;
            ih0Var.n(new rd8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(ih0Var);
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
                ih0 ih0Var = this.sheetsStack.get(i);
                if (ih0Var != null && ih0Var.x()) {
                    bm.E2(ih0Var.d());
                    bVar.addView(ih0Var.d());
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
        ArrayList<ih0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<ih0> arrayList2 = this.sheetsStack;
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
                    mf4.g(e, true);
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
                    mf4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            bm.E2(xtaVar);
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
        gua guaVar = this.simpleMenuOverlay;
        if (guaVar != null && guaVar.I) {
            if (z) {
                guaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<ih0> arrayList = this.sheetsStack;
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
        jq5 jq5Var;
        a aVar = new a(context, getResourceProvider());
        lxb.h(nwb.s8, this.themedColors, aVar);
        lxb.l(aVar, 3, nwb.t8, this.themedColors);
        lxb.a(aVar, nwb.z8, this.themedColors, true);
        lxb.l(aVar, 1, nwb.v8, this.themedColors);
        lxb.b(aVar, nwb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((jq5Var = this.parentLayout) == null || !((ActionBarLayout) jq5Var).T0)) {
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
            jq5 jq5Var = this.parentLayout;
            if ((jq5Var instanceof ActionBarLayout) && ((ActionBarLayout) jq5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof px)) {
                px pxVar = (px) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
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

    public zkb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        zkb zkbVar = new zkb(this);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).b) {
            zkbVar.r1 = true;
        }
        this.sheetsStack.add(zkbVar);
        updateSheetsVisibility();
        return zkbVar;
    }

    public xta createSimpleActionBar(Context context) {
        jq5 jq5Var;
        xta xtaVar = new xta(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((jq5Var = this.parentLayout) == null || !((ActionBarLayout) jq5Var).T0)) {
            return xtaVar;
        }
        xtaVar.setOccupyStatusBar(false);
        return xtaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                ih0 ih0Var = this.sheetsStack.get(i);
                if (ih0Var != null && ih0Var.x()) {
                    bm.E2(ih0Var.d());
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
            mf4.g(e, true);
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
        kh0 kh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (kh0Var = this.previewDelegate) != null) {
            ((tk3) ((qj9) kh0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null) {
            ((ActionBarLayout) jq5Var).t();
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
        jq5 jq5Var = this.parentLayout;
        if ((jq5Var instanceof ActionBarLayout) && ((ActionBarLayout) jq5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof px)) {
            px pxVar = (px) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (pxVar.s()) {
                return pxVar.L;
            }
            return null;
        }
        return null;
    }

    public eq5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public nh0 getBaseSimpleGlass() {
        nh0 nh0Var = this.simpleGlass;
        if (nh0Var == null) {
            nh0 nh0Var2 = new nh0(this.glassEngine, new i6(this, (byte) 4));
            this.simpleGlass = nh0Var2;
            return nh0Var2;
        }
        return nh0Var;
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

    public sx2 getContactsController() {
        return sx2.r(getAccountInstance().a);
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

    public ws3 getDownloadController() {
        return ws3.q(getAccountInstance().a);
    }

    public vv3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return vv3.b;
        }
        return vv3.a;
    }

    public hf4 getFileLoader() {
        return hf4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && jq5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public qz4 getGiftAuctionsController() {
        return qz4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) jq5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public im0 getItemOptionsGlassColors() {
        return null;
    }

    public ih0 getLastSheet() {
        ArrayList<ih0> arrayList = this.sheetsStack;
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

    public zkb getLastStoryViewer() {
        ArrayList<ih0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof zkb) && this.sheetsStack.get(size).s()) {
                    return (zkb) this.sheetsStack.get(size);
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

    public hf9 getListViewForSimpleGlass() {
        return null;
    }

    public ej6 getLocationController() {
        return ej6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public dy6 getMediaDataController() {
        return dy6.d0(getAccountInstance().a);
    }

    public xi7 getMessagesController() {
        return xi7.s1(getAccountInstance().a);
    }

    public ml7 getMessagesStorage() {
        return ml7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int w0 = nwb.w0(nwb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                ih0 ih0Var = this.sheetsStack.get(i);
                if (ih0Var.x()) {
                    w0 = ih0Var.e(w0);
                }
            }
        }
        return w0;
    }

    public dv7 getNotificationCenter() {
        return dv7.f(getAccountInstance().a);
    }

    public cx7 getNotificationsController() {
        return cx7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public zkb getOrCreateStoryViewer(int i) {
        zkb zkbVar;
        ArrayList<ih0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        zkb zkbVar2 = null;
        if (!arrayList.isEmpty() && (k10.g(1, this.sheetsStack) instanceof zkb)) {
            zkbVar = (zkb) k10.g(1, this.sheetsStack);
        } else {
            zkbVar = null;
        }
        if (zkbVar != null && zkbVar.h != i) {
            zkbVar.o(true);
            removeSheet(zkbVar);
        } else {
            zkbVar2 = zkbVar;
        }
        if (zkbVar2 == null) {
            zkb zkbVar3 = new zkb(this);
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null && ((ActionBarLayout) jq5Var).b) {
                zkbVar3.r1 = true;
            }
            this.sheetsStack.add(zkbVar3);
            updateSheetsVisibility();
            return zkbVar3;
        }
        return zkbVar2;
    }

    public Activity getParentActivity() {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null) {
            return jq5Var.getParentActivity();
        }
        return null;
    }

    public jq5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public iwb getResourceProvider() {
        return this.resourceProvider;
    }

    public k6a getScrollViewForSimpleGlass() {
        return null;
    }

    public t5a getSecretChatHelper() {
        return t5a.i(getAccountInstance().a);
    }

    public qfa getSendMessagesHelper() {
        return qfa.B(getAccountInstance().a);
    }

    public xta getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public gua getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            xta xtaVar = this.simpleActionBar;
            if (xtaVar != null && (xtaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        gua guaVar = this.simpleMenuOverlay;
        if (guaVar == null || guaVar.getParent() != viewGroup) {
            gua guaVar2 = this.simpleMenuOverlay;
            if (guaVar2 != null) {
                guaVar2.a(false);
                bm.E2(this.simpleMenuOverlay);
            }
            gua guaVar3 = new gua(viewGroup.getContext());
            this.simpleMenuOverlay = guaVar3;
            viewGroup.addView(guaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<nxb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return nwb.w0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return nwb.Q0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return nwb.U0(str);
    }

    public njc getUserConfig() {
        return njc.h(getAccountInstance().a);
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
        ArrayList<ih0> arrayList = this.sheetsStack;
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
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && jq5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int x0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || nwb.C0().o()) {
                iwb resourceProvider = getResourceProvider();
                int i = nwb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = nwb.w8;
                } else if (this.simpleActionBar != null) {
                    i = nwb.a7;
                }
                if (resourceProvider != null) {
                    x0 = resourceProvider.g(i);
                } else {
                    x0 = nwb.x0(null, i, true);
                }
                if (vo2.h(x0) <= 0.699999988079071d) {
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
                ih0 ih0Var = this.sheetsStack.get(i);
                if ((ih0Var instanceof zkb) && view == ((zkb) ih0Var).s) {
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
                xta xtaVar = this.simpleActionBar;
                if (xtaVar != null) {
                    title = xtaVar.getTitle();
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
            mf4.g(e, true);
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
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !bm.R1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (nwb.x0(null, nwb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            bm.n3(parentActivity, z);
        }
        ArrayList<ih0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ih0 ih0Var = this.sheetsStack.get(size);
                ih0Var.b(false);
                ih0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public sbd onInsetsInternal(View view, sbd sbdVar) {
        int i;
        int i2 = 0;
        yv5 I0 = bm.I0(sbdVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            xta xtaVar = this.simpleActionBar;
            if (xtaVar != null && xtaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, bm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            nh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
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
        return sbd.b;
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
        gua guaVar = this.simpleMenuOverlay;
        if (guaVar != null) {
            guaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            zkb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            ykb ykbVar = lastStoryViewer.A0;
            if (ykbVar != null) {
                ykbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!wf6.a(lastStoryViewer.B0)) {
                tf6 tf6Var = lastStoryViewer.E0;
                if (tf6Var != null) {
                    tf6Var.e(0L, null);
                }
                sf6 sf6Var = lastStoryViewer.B0;
                if (sf6Var != null) {
                    if (sf6Var.n) {
                        sf6Var.d();
                    } else {
                        sf6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            nm9 nm9Var = lastStoryViewer.u1;
            if (nm9Var != null) {
                nm9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<ih0> arrayList = this.sheetsStack;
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
            zkb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().W0(false);
            }
            nm9 nm9Var = lastStoryViewer.u1;
            if (nm9Var != null) {
                nm9Var.a(false);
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
        hf9 hf9Var;
        int i;
        View createView = createView(context);
        hf9 listViewForSimpleGlass = getListViewForSimpleGlass();
        k6a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            hf9Var = listViewForSimpleGlass;
        } else {
            hf9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = hf9Var;
        if (hf9Var != null && (createView instanceof FrameLayout)) {
            nh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                iwb iwbVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new mh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                y35 y35Var = baseSimpleGlass.a;
                y35Var.getClass();
                scrollViewForSimpleGlass.M.add(new s35(y35Var, scrollViewForSimpleGlass));
                t35 t35Var = new t35(y35Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(t35Var)) {
                    scrollViewForSimpleGlass.K.add(t35Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, iwbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            xta xtaVar = this.simpleActionBar;
            if (xtaVar != null && xtaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, bm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            nh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = k1f.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        jq5 jq5Var;
        if (allowPresentFragment() && (jq5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) jq5Var;
            actionBarLayout.getClass();
            gq5 gq5Var = new gq5(eVar);
            gq5Var.b = z;
            gq5Var.c = z2;
            gq5Var.d = true;
            gq5Var.e = false;
            gq5Var.f = null;
            if (actionBarLayout.R(gq5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        jq5 jq5Var;
        if (allowPresentFragment() && (jq5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) jq5Var;
            actionBarLayout.getClass();
            gq5 gq5Var = new gq5(eVar);
            gq5Var.e = true;
            if (actionBarLayout.R(gq5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        jq5 jq5Var;
        if (allowPresentFragment() && (jq5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) jq5Var;
            actionBarLayout.getClass();
            gq5 gq5Var = new gq5(eVar);
            gq5Var.e = true;
            gq5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(gq5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        jq5 jq5Var;
        if (!this.isFinished && (jq5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) jq5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(ih0 ih0Var) {
        ArrayList<ih0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(ih0Var);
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
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) jq5Var;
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
            bqb.d("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null) {
            jq5Var.setFragmentPanTranslationOffset(i);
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
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                ih0 ih0Var = this.sheetsStack.get(i2);
                if (ih0Var != null) {
                    ih0Var.g(i);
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
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null) {
                jq5Var.setNavigationBarColor(i);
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
            y35 y35Var = this.glassEngine;
            RectF rectF2 = y35Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    y35Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                y35Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(jq5 jq5Var) {
        boolean z;
        jq5 jq5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != jq5Var) {
            this.parentLayout = jq5Var;
            if (jq5Var != null && ((ActionBarLayout) jq5Var).f) {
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
                        mf4.g(e, true);
                    }
                }
                jq5 jq5Var3 = this.parentLayout;
                if (jq5Var3 != null && jq5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                jq5 jq5Var4 = this.parentLayout;
                if (jq5Var4 != null && jq5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (jq5Var2 = this.parentLayout) != null && jq5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                bm.E2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    xta createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 0));
                    return;
                }
                return;
            }
            jq5 jq5Var5 = this.parentLayout;
            if (jq5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(jq5Var5.getView().getContext());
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

    public void setPreviewDelegate(kh0 kh0Var) {
        this.previewDelegate = kh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(iwb iwbVar) {
        this.resourceProvider = iwbVar;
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
            final qm0 c = this.simpleGlass.c.c(i31Var, null, false);
            c.q(v2e.c(getResourceProvider()));
            if (e41Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(bm.M(f));
            i31Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    y35 y35Var = e.this.glassEngine;
                    ArrayList arrayList = y35Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((x35) arrayList.get(size)).b == c && ((x35) arrayList.remove(size)).i) {
                            y35Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public jq5[] showAsSheet(e eVar, jh0 jh0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        jq5[] jq5VarArr = {new dq5(getParentActivity(), new m0(r7, (byte) 29))};
        jq5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(jq5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), jh0Var, jq5VarArr, eVar, r7);
        vy0[] vy0VarArr = {dVar};
        if (jh0Var != null) {
            dVar.n0(false);
            vy0VarArr[0].T0 = jh0Var.a;
        }
        vy0 vy0Var = vy0VarArr[0];
        eVar.parentDialog = vy0Var;
        vy0Var.Q0 = true;
        vy0Var.show();
        return jq5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        jq5 jq5Var;
        if (dialog != null && (jq5Var = this.parentLayout) != null && !((ActionBarLayout) jq5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<ih0> arrayList = this.sheetsStack;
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
                    mf4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new bg(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && (activity = (actionBarLayout = (ActionBarLayout) jq5Var).R0) != null) {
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
                ih0 ih0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                ih0Var.b(z);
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
        jq5 jq5Var;
        if (this.isFinished || (jq5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) jq5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        jq5 jq5Var;
        return allowPresentFragment() && (jq5Var = this.parentLayout) != null && ((ActionBarLayout) jq5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        jq5 jq5Var;
        return allowPresentFragment() && (jq5Var = this.parentLayout) != null && ((ActionBarLayout) jq5Var).S(eVar);
    }

    public boolean presentFragment(gq5 gq5Var) {
        jq5 jq5Var;
        return allowPresentFragment() && (jq5Var = this.parentLayout) != null && ((ActionBarLayout) jq5Var).R(gq5Var);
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

    public zkb getOrCreateStoryViewer() {
        ArrayList<ih0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        zkb zkbVar = (arrayList.isEmpty() || !(k10.g(1, this.sheetsStack) instanceof zkb)) ? null : (zkb) k10.g(1, this.sheetsStack);
        if (zkbVar == null) {
            zkbVar = new zkb(this);
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null && ((ActionBarLayout) jq5Var).b) {
                zkbVar.r1 = true;
            }
            this.sheetsStack.add(zkbVar);
            updateSheetsVisibility();
        }
        return zkbVar;
    }

    public jq5[] showAsSheet(e eVar) {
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
