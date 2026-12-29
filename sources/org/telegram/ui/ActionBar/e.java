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
import org.telegram.ui.l;
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private l31 bulletinDelegate;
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
    protected lr5 parentLayout;
    private bi0 previewDelegate;
    private boolean removingFromStack;
    protected ule resourceProvider;
    public ArrayList<zh0> sheetsStack;
    protected gva simpleActionBar;
    private sva simpleButtonMenuHost;
    private di0 simpleGlass;
    private pva simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = t9f.w0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final d65 glassEngine = new d65();
    private final ule themedColors = new ve(this, (byte) 1);
    protected ex5 mSystemInsets = ex5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new yh0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        y54 v;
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
        y54 v;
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

    public void addSheet(zh0 zh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        lmb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.z0 = zh0Var;
            zh0Var.m(new dg8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(zh0Var);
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
                zh0 zh0Var = this.sheetsStack.get(i);
                if (zh0Var != null && zh0Var.w()) {
                    nm.F2(zh0Var.d());
                    bVar.addView(zh0Var.d());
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
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<zh0> arrayList2 = this.sheetsStack;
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
                    ug4.g(e, true);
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
                    ug4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            nm.F2(gvaVar);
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
        pva pvaVar = this.simpleMenuOverlay;
        if (pvaVar != null && pvaVar.L) {
            if (z) {
                pvaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<zh0> arrayList = this.sheetsStack;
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
        lr5 lr5Var;
        a aVar = new a(context, getResourceProvider());
        ane.h(yle.m8, this.themedColors, aVar);
        ane.l(aVar, 3, yle.n8, this.themedColors);
        ane.a(aVar, yle.t8, this.themedColors, true);
        ane.l(aVar, 1, yle.p8, this.themedColors);
        ane.b(aVar, yle.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((lr5Var = this.parentLayout) == null || !((ActionBarLayout) lr5Var).W0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public l createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof ay) && getLastSheet().s()) {
                return ((ay) getLastSheet()).O;
            }
            lr5 lr5Var = this.parentLayout;
            if ((lr5Var instanceof ActionBarLayout) && ((ActionBarLayout) lr5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof ay)) {
                ay ayVar = (ay) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (ayVar.s()) {
                    return ayVar.O;
                }
            }
        }
        l lVar = new l(this);
        ay ayVar2 = lVar.O;
        addSheet(ayVar2);
        iz0.a(ayVar2);
        return lVar;
    }

    public lmb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        lmb lmbVar = new lmb(this);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).b) {
            lmbVar.u1 = true;
        }
        this.sheetsStack.add(lmbVar);
        updateSheetsVisibility();
        return lmbVar;
    }

    public gva createSimpleActionBar(Context context) {
        lr5 lr5Var;
        gva gvaVar = new gva(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((lr5Var = this.parentLayout) == null || !((ActionBarLayout) lr5Var).W0)) {
            return gvaVar;
        }
        gvaVar.setOccupyStatusBar(false);
        return gvaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                zh0 zh0Var = this.sheetsStack.get(i);
                if (zh0Var != null && zh0Var.w()) {
                    nm.F2(zh0Var.d());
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
            ug4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = nm.a;
    }

    public boolean e0(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        bi0 bi0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (bi0Var = this.previewDelegate) != null) {
            ((ul3) ((o79) bi0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null) {
            ((ActionBarLayout) lr5Var).t();
        }
    }

    public j5 getAccountInstance() {
        return j5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public l getArticleViewer() {
        if ((getLastSheet() instanceof ay) && getLastSheet().s()) {
            return ((ay) getLastSheet()).O;
        }
        lr5 lr5Var = this.parentLayout;
        if ((lr5Var instanceof ActionBarLayout) && ((ActionBarLayout) lr5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof ay)) {
            ay ayVar = (ay) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (ayVar.s()) {
                return ayVar.O;
            }
            return null;
        }
        return null;
    }

    public gr5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public di0 getBaseSimpleGlass() {
        di0 di0Var = this.simpleGlass;
        if (di0Var == null) {
            di0 di0Var2 = new di0(this.glassEngine, new h6(this, (byte) 3));
            this.simpleGlass = di0Var2;
            return di0Var2;
        }
        return di0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public l31 getBulletinDelegate() {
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

    public jx2 getContactsController() {
        return jx2.r(getAccountInstance().a);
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

    public bu3 getDownloadController() {
        return bu3.q(getAccountInstance().a);
    }

    public zw3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return zw3.b;
        }
        return zw3.a;
    }

    public pg4 getFileLoader() {
        return pg4.I(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && lr5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public h15 getGiftAuctionsController() {
        return h15.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) lr5Var;
            if ((actionBarLayout.h && actionBarLayout.N == null) || actionBarLayout.e0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public an0 getItemOptionsGlassColors() {
        return null;
    }

    public zh0 getLastSheet() {
        ArrayList<zh0> arrayList = this.sheetsStack;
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

    public lmb getLastStoryViewer() {
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof lmb) && this.sheetsStack.get(size).s()) {
                    return (lmb) this.sheetsStack.get(size);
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

    public ch9 getListViewForSimpleGlass() {
        return null;
    }

    public zk6 getLocationController() {
        return zk6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.x();
    }

    public zz6 getMediaDataController() {
        return zz6.e0(getAccountInstance().a);
    }

    public mk7 getMessagesController() {
        return mk7.w1(getAccountInstance().a);
    }

    public cn7 getMessagesStorage() {
        return cn7.c0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = yle.u0(yle.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                zh0 zh0Var = this.sheetsStack.get(i);
                if (zh0Var.w()) {
                    u0 = zh0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public ex7 getNotificationCenter() {
        return ex7.f(getAccountInstance().a);
    }

    public dz7 getNotificationsController() {
        return dz7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public lmb getOrCreateStoryViewer(int i) {
        lmb lmbVar;
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        lmb lmbVar2 = null;
        if (!arrayList.isEmpty() && (h50.g(1, this.sheetsStack) instanceof lmb)) {
            lmbVar = (lmb) h50.g(1, this.sheetsStack);
        } else {
            lmbVar = null;
        }
        if (lmbVar != null && lmbVar.h != i) {
            lmbVar.o(true);
            removeSheet(lmbVar);
        } else {
            lmbVar2 = lmbVar;
        }
        if (lmbVar2 == null) {
            lmb lmbVar3 = new lmb(this);
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && ((ActionBarLayout) lr5Var).b) {
                lmbVar3.u1 = true;
            }
            this.sheetsStack.add(lmbVar3);
            updateSheetsVisibility();
            return lmbVar3;
        }
        return lmbVar2;
    }

    public Activity getParentActivity() {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null) {
            return lr5Var.getParentActivity();
        }
        return null;
    }

    public lr5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public ule getResourceProvider() {
        return this.resourceProvider;
    }

    public m8a getScrollViewForSimpleGlass() {
        return null;
    }

    public t7a getSecretChatHelper() {
        return t7a.i(getAccountInstance().a);
    }

    public oha getSendMessagesHelper() {
        return oha.B(getAccountInstance().a);
    }

    public gva getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public int getSimpleGlassBackgroundColorKey() {
        return yle.U6;
    }

    public int getSimpleGlassTopInset() {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null && gvaVar.getOccupyStatusBar()) {
            return Math.max(this.mSystemInsets.b, nm.m);
        }
        return this.mSystemInsets.b;
    }

    public pva getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            gva gvaVar = this.simpleActionBar;
            if (gvaVar != null && (gvaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        pva pvaVar = this.simpleMenuOverlay;
        if (pvaVar == null || pvaVar.getParent() != viewGroup) {
            pva pvaVar2 = this.simpleMenuOverlay;
            if (pvaVar2 != null) {
                pvaVar2.a(false);
                nm.F2(this.simpleMenuOverlay);
            }
            pva pvaVar3 = new pva(viewGroup.getContext());
            this.simpleMenuOverlay = pvaVar3;
            viewGroup.addView(pvaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<cne> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return yle.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return yle.R0(str);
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
        return yle.W0(str);
    }

    public t9f getUserConfig() {
        return t9f.h(getAccountInstance().a);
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
        ArrayList<zh0> arrayList = this.sheetsStack;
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
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && lr5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            if (!hasForceLightStatusBar() || yle.B0().o()) {
                ule resourceProvider = getResourceProvider();
                int i = yle.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    i = yle.q8;
                } else if (this.simpleActionBar != null) {
                    i = yle.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = yle.v0(null, i, true);
                }
                if (so2.h(v0) <= 0.699999988079071d) {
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
                zh0 zh0Var = this.sheetsStack.get(i);
                if ((zh0Var instanceof lmb) && view == ((lmb) zh0Var).s) {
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
                gva gvaVar = this.simpleActionBar;
                if (gvaVar != null) {
                    title = gvaVar.getTitle();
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
            ug4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.Y();
            r6 r6Var = aVar.I;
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
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !nm.S1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (yle.v0(null, yle.m8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            nm.p3(parentActivity, z);
        }
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                zh0 zh0Var = this.sheetsStack.get(size);
                zh0Var.b(false);
                zh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public b4g onInsetsInternal(View view, b4g b4gVar) {
        int i = 0;
        ex5 J0 = nm.J0(b4gVar, false);
        this.mSystemInsets = J0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            di0.i(viewGroup, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < nm.M(40.0f)) {
                i = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i);
        }
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        int i5 = J0.d;
        this.bottomInset = i5;
        onInsets(i2, i3, i4, i5);
        return b4g.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.Y();
            r6 r6Var = aVar.I;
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
        pva pvaVar = this.simpleMenuOverlay;
        if (pvaVar != null) {
            pvaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            lmb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = true;
            kmb kmbVar = lastStoryViewer.D0;
            if (kmbVar != null) {
                kmbVar.release(null);
                lastStoryViewer.D0 = null;
            }
            if (!ah6.a(lastStoryViewer.E0)) {
                xg6 xg6Var = lastStoryViewer.H0;
                if (xg6Var != null) {
                    xg6Var.e(0L, null);
                }
                wg6 wg6Var = lastStoryViewer.E0;
                if (wg6Var != null) {
                    if (wg6Var.n) {
                        wg6Var.d();
                    } else {
                        wg6Var.h();
                    }
                    lastStoryViewer.E0 = null;
                }
            }
            mo9 mo9Var = lastStoryViewer.x1;
            if (mo9Var != null) {
                mo9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = true;
            aVar.Y();
        }
        if (getLastStoryViewer() != null) {
            lmb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = false;
            if (!l.u().Z && lastStoryViewer.x() != null) {
                lastStoryViewer.x().W0(false);
            }
            mo9 mo9Var = lastStoryViewer.x1;
            if (mo9Var != null) {
                mo9Var.a(false);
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
        ch9 ch9Var;
        View createView = createView(context);
        ch9 listViewForSimpleGlass = getListViewForSimpleGlass();
        m8a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            ch9Var = listViewForSimpleGlass;
        } else {
            ch9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = ch9Var;
        if (ch9Var != null && (createView instanceof FrameLayout)) {
            di0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                ule uleVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new ci0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                d65 d65Var = baseSimpleGlass.a;
                d65Var.getClass();
                scrollViewForSimpleGlass.P.add(new x55(d65Var, scrollViewForSimpleGlass));
                y55 y55Var = new y55(d65Var);
                ArrayList arrayList = scrollViewForSimpleGlass.N;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.N = arrayList;
                }
                if (!arrayList.contains(y55Var)) {
                    scrollViewForSimpleGlass.N.add(y55Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, uleVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            di0.i(this.listViewForSimpleGlass, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = euh.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        lr5 lr5Var;
        if (allowPresentFragment() && (lr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) lr5Var;
            actionBarLayout.getClass();
            ir5 ir5Var = new ir5(eVar);
            ir5Var.b = z;
            ir5Var.c = z2;
            ir5Var.d = true;
            ir5Var.e = false;
            ir5Var.f = null;
            if (actionBarLayout.R(ir5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        lr5 lr5Var;
        if (allowPresentFragment() && (lr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) lr5Var;
            actionBarLayout.getClass();
            ir5 ir5Var = new ir5(eVar);
            ir5Var.e = true;
            if (actionBarLayout.R(ir5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        lr5 lr5Var;
        if (allowPresentFragment() && (lr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) lr5Var;
            actionBarLayout.getClass();
            ir5 ir5Var = new ir5(eVar);
            ir5Var.e = true;
            ir5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(ir5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        lr5 lr5Var;
        if (!this.isFinished && (lr5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) lr5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(zh0 zh0Var) {
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(zh0Var);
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
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) lr5Var;
            actionBarLayout.b1 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                nm.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(l31 l31Var) {
        this.bulletinDelegate = l31Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            rfe.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null) {
            lr5Var.setFragmentPanTranslationOffset(i);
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
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                zh0 zh0Var = this.sheetsStack.get(i2);
                if (zh0Var != null) {
                    zh0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).E0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (nm.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            nm.m3(parentActivity, z);
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null) {
                lr5Var.setNavigationBarColor(i);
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
            d65 d65Var = this.glassEngine;
            RectF rectF2 = d65Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    d65Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                d65Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(lr5 lr5Var) {
        boolean z;
        lr5 lr5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != lr5Var) {
            this.parentLayout = lr5Var;
            if (lr5Var != null && ((ActionBarLayout) lr5Var).f) {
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
                        ug4.g(e, true);
                    }
                }
                lr5 lr5Var3 = this.parentLayout;
                if (lr5Var3 != null && lr5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                lr5 lr5Var4 = this.parentLayout;
                if (lr5Var4 != null && lr5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.O || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (lr5Var2 = this.parentLayout) != null && lr5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                nm.F2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    gva createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new wh0(this, (byte) 0));
                    return;
                }
                return;
            }
            lr5 lr5Var5 = this.parentLayout;
            if (lr5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(lr5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.x0 = this;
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

    public void setPreviewDelegate(bi0 bi0Var) {
        this.previewDelegate = bi0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(ule uleVar) {
        this.resourceProvider = uleVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.T(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.O) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(o41 o41Var) {
        float f;
        t31 t31Var = o41Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && t31Var != null && t31Var.canHaveGlassBackground()) {
            final in0 c = this.simpleGlass.c.c(t31Var, null, false);
            c.q(awg.c(getResourceProvider()));
            if (o41Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(nm.M(f));
            t31Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    d65 d65Var = e.this.glassEngine;
                    ArrayList arrayList = d65Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((c65) arrayList.get(size)).b == c && ((c65) arrayList.remove(size)).i) {
                            d65Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public lr5[] showAsSheet(e eVar, ai0 ai0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        lr5[] lr5VarArr = {new fr5(getParentActivity(), new ag0(r8, (byte) 1))};
        lr5VarArr[0].setIsSheet(true);
        LaunchActivity.N1.T.add(lr5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), ai0Var, eVar.isSupportEdgeToEdge(), eVar, lr5VarArr, r8);
        dz0[] dz0VarArr = {dVar};
        if (ai0Var != null) {
            dVar.o0(false);
            dz0VarArr[0].W0 = ai0Var.a;
        }
        dz0 dz0Var = dz0VarArr[0];
        eVar.parentDialog = dz0Var;
        dz0Var.T0 = true;
        dz0Var.show();
        return lr5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        lr5 lr5Var;
        if (dialog != null && (lr5Var = this.parentLayout) != null && !((ActionBarLayout) lr5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.U && (z || !actionBarLayout.i())) {
                ArrayList<zh0> arrayList = this.sheetsStack;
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
                    ug4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new yg(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        pva simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.L) {
                return true;
            }
            sva svaVar = this.simpleButtonMenuHost;
            if (svaVar == null) {
                svaVar = new sva(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = svaVar;
            }
            sva svaVar2 = svaVar;
            if (!svaVar.f) {
                svaVar.e = view;
            }
            boolean z2 = svaVar2.f;
            if (!z2) {
                svaVar2.n = z;
            }
            if (!z2) {
                svaVar2.r = rectF;
                svaVar2.s = i;
                svaVar2.w = i2;
            }
            simpleMenuOverlay.setOnClosed(runnable);
            simpleMenuOverlay.h(this.simpleButtonMenuHost, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
            return true;
        }
        return false;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && (activity = (actionBarLayout = (ActionBarLayout) lr5Var).U0) != null) {
            if (actionBarLayout.d0) {
                AnimatorSet animatorSet = actionBarLayout.O;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.O = null;
                }
                if (actionBarLayout.I0 != null) {
                    actionBarLayout.H();
                } else if (actionBarLayout.J0 != null) {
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
                zh0 zh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                zh0Var.b(z);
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
        lr5 lr5Var;
        if (this.isFinished || (lr5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) lr5Var).k(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        lr5 lr5Var;
        return allowPresentFragment() && (lr5Var = this.parentLayout) != null && ((ActionBarLayout) lr5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        lr5 lr5Var;
        return allowPresentFragment() && (lr5Var = this.parentLayout) != null && ((ActionBarLayout) lr5Var).S(eVar);
    }

    public boolean presentFragment(ir5 ir5Var) {
        lr5 lr5Var;
        return allowPresentFragment() && (lr5Var = this.parentLayout) != null && ((ActionBarLayout) lr5Var).R(ir5Var);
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

    public lmb getOrCreateStoryViewer() {
        ArrayList<zh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        lmb lmbVar = (arrayList.isEmpty() || !(h50.g(1, this.sheetsStack) instanceof lmb)) ? null : (lmb) h50.g(1, this.sheetsStack);
        if (lmbVar == null) {
            lmbVar = new lmb(this);
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && ((ActionBarLayout) lr5Var).b) {
                lmbVar.u1 = true;
            }
            this.sheetsStack.add(lmbVar);
            updateSheetsVisibility();
        }
        return lmbVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, h16 h16Var, boolean z) {
        showSimpleMenu(view, h16Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, h16 h16Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = h16Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            h16Var.p = new xh0(this, (byte) 0);
        } else {
            h16Var.c0();
        }
    }

    public lr5[] showAsSheet(e eVar) {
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
