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
    private p21 bulletinDelegate;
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
    protected ro5 parentLayout;
    private zg0 previewDelegate;
    private boolean removingFromStack;
    protected stb resourceProvider;
    public ArrayList<xg0> sheetsStack;
    protected bra simpleActionBar;
    private ch0 simpleGlass;
    private kra simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = ygc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final e25 glassEngine = new e25();
    private final stb themedColors = new nd(this, (byte) 1);
    protected fu5 mSystemInsets = fu5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new wg0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        v44 v;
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
        v44 v;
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

    public void addSheet(xg0 xg0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        hib lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = xg0Var;
            xg0Var.n(new wa8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(xg0Var);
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
                xg0 xg0Var = this.sheetsStack.get(i);
                if (xg0Var != null && xg0Var.w()) {
                    ol.C2(xg0Var.d());
                    bVar.addView(xg0Var.d());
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
        ArrayList<xg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<xg0> arrayList2 = this.sheetsStack;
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
                    ve4.g(e, true);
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
                    ve4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            ol.C2(braVar);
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
        kra kraVar = this.simpleMenuOverlay;
        if (kraVar != null && kraVar.I) {
            if (z) {
                kraVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<xg0> arrayList = this.sheetsStack;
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
        ro5 ro5Var;
        a aVar = new a(context, getResourceProvider());
        vub.h(xtb.s8, this.themedColors, aVar);
        vub.l(aVar, 3, xtb.t8, this.themedColors);
        vub.a(aVar, xtb.z8, this.themedColors, true);
        vub.l(aVar, 1, xtb.v8, this.themedColors);
        vub.b(aVar, xtb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((ro5Var = this.parentLayout) == null || !((ActionBarLayout) ro5Var).T0)) {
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
            if ((getLastSheet() instanceof ex) && getLastSheet().s()) {
                return ((ex) getLastSheet()).L;
            }
            ro5 ro5Var = this.parentLayout;
            if ((ro5Var instanceof ActionBarLayout) && ((ActionBarLayout) ro5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof ex)) {
                ex exVar = (ex) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (exVar.s()) {
                    return exVar.L;
                }
            }
        }
        o oVar = new o(this);
        ex exVar2 = oVar.L;
        addSheet(exVar2);
        qy0.a(exVar2);
        return oVar;
    }

    public hib createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        hib hibVar = new hib(this);
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).b) {
            hibVar.r1 = true;
        }
        this.sheetsStack.add(hibVar);
        updateSheetsVisibility();
        return hibVar;
    }

    public bra createSimpleActionBar(Context context) {
        ro5 ro5Var;
        bra braVar = new bra(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((ro5Var = this.parentLayout) == null || !((ActionBarLayout) ro5Var).T0)) {
            return braVar;
        }
        braVar.setOccupyStatusBar(false);
        return braVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                xg0 xg0Var = this.sheetsStack.get(i);
                if (xg0Var != null && xg0Var.w()) {
                    ol.C2(xg0Var.d());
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
            ve4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = ol.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        zg0 zg0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (zg0Var = this.previewDelegate) != null) {
            ((jk3) ((jk9) zg0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null) {
            ((ActionBarLayout) ro5Var).t();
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
        if ((getLastSheet() instanceof ex) && getLastSheet().s()) {
            return ((ex) getLastSheet()).L;
        }
        ro5 ro5Var = this.parentLayout;
        if ((ro5Var instanceof ActionBarLayout) && ((ActionBarLayout) ro5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof ex)) {
            ex exVar = (ex) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (exVar.s()) {
                return exVar.L;
            }
            return null;
        }
        return null;
    }

    public mo5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public ch0 getBaseSimpleGlass() {
        ch0 ch0Var = this.simpleGlass;
        if (ch0Var == null) {
            ch0 ch0Var2 = new ch0(this.glassEngine, new h6(this, (byte) 4));
            this.simpleGlass = ch0Var2;
            return ch0Var2;
        }
        return ch0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public p21 getBulletinDelegate() {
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

    public ix2 getContactsController() {
        return ix2.r(getAccountInstance().a);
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

    public ms3 getDownloadController() {
        return ms3.q(getAccountInstance().a);
    }

    public lv3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return lv3.b;
        }
        return lv3.a;
    }

    public qe4 getFileLoader() {
        return qe4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ro5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public xy4 getGiftAuctionsController() {
        return xy4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ro5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public xg0 getLastSheet() {
        ArrayList<xg0> arrayList = this.sheetsStack;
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

    public hib getLastStoryViewer() {
        ArrayList<xg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof hib) && this.sheetsStack.get(size).s()) {
                    return (hib) this.sheetsStack.get(size);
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

    public mc9 getListViewForSimpleGlass() {
        return null;
    }

    public jh6 getLocationController() {
        return jh6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.y();
    }

    public hw6 getMediaDataController() {
        return hw6.d0(getAccountInstance().a);
    }

    public zg7 getMessagesController() {
        return zg7.s1(getAccountInstance().a);
    }

    public pj7 getMessagesStorage() {
        return pj7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = xtb.v0(xtb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                xg0 xg0Var = this.sheetsStack.get(i);
                if (xg0Var.w()) {
                    v0 = xg0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public es7 getNotificationCenter() {
        return es7.f(getAccountInstance().a);
    }

    public fu7 getNotificationsController() {
        return fu7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public hib getOrCreateStoryViewer(int i) {
        hib hibVar;
        ArrayList<xg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        hib hibVar2 = null;
        if (!arrayList.isEmpty() && (z00.g(1, this.sheetsStack) instanceof hib)) {
            hibVar = (hib) z00.g(1, this.sheetsStack);
        } else {
            hibVar = null;
        }
        if (hibVar != null && hibVar.h != i) {
            hibVar.o(true);
            removeSheet(hibVar);
        } else {
            hibVar2 = hibVar;
        }
        if (hibVar2 == null) {
            hib hibVar3 = new hib(this);
            ro5 ro5Var = this.parentLayout;
            if (ro5Var != null && ((ActionBarLayout) ro5Var).b) {
                hibVar3.r1 = true;
            }
            this.sheetsStack.add(hibVar3);
            updateSheetsVisibility();
            return hibVar3;
        }
        return hibVar2;
    }

    public Activity getParentActivity() {
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null) {
            return ro5Var.getParentActivity();
        }
        return null;
    }

    public ro5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public stb getResourceProvider() {
        return this.resourceProvider;
    }

    public y3a getScrollViewForSimpleGlass() {
        return null;
    }

    public h3a getSecretChatHelper() {
        return h3a.i(getAccountInstance().a);
    }

    public dda getSendMessagesHelper() {
        return dda.B(getAccountInstance().a);
    }

    public bra getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public kra getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            bra braVar = this.simpleActionBar;
            if (braVar != null && (braVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        kra kraVar = this.simpleMenuOverlay;
        if (kraVar == null || kraVar.getParent() != viewGroup) {
            kra kraVar2 = this.simpleMenuOverlay;
            if (kraVar2 != null) {
                kraVar2.a(false);
                ol.C2(this.simpleMenuOverlay);
            }
            kra kraVar3 = new kra(viewGroup.getContext());
            this.simpleMenuOverlay = kraVar3;
            viewGroup.addView(kraVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<xub> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return xtb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return xtb.P0(str);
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
        return xtb.T0(str);
    }

    public ygc getUserConfig() {
        return ygc.h(getAccountInstance().a);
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
        ArrayList<xg0> arrayList = this.sheetsStack;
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
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ro5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || xtb.B0().o()) {
                stb resourceProvider = getResourceProvider();
                int i = xtb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.B()) {
                    i = xtb.w8;
                } else if (this.simpleActionBar != null) {
                    i = xtb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.g(i);
                } else {
                    w0 = xtb.w0(null, i, true);
                }
                if (lo2.h(w0) <= 0.699999988079071d) {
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
                xg0 xg0Var = this.sheetsStack.get(i);
                if ((xg0Var instanceof hib) && view == ((hib) xg0Var).s) {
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
                bra braVar = this.simpleActionBar;
                if (braVar != null) {
                    title = braVar.getTitle();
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
            ve4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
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
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !ol.P1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (xtb.w0(null, xtb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            ol.l3(parentActivity, z);
        }
        ArrayList<xg0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                xg0 xg0Var = this.sheetsStack.get(size);
                xg0Var.b(false);
                xg0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public e9d onInsetsInternal(View view, e9d e9dVar) {
        int i;
        int i2 = 0;
        fu5 I0 = ol.I0(e9dVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            bra braVar = this.simpleActionBar;
            if (braVar != null && braVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, ol.m);
            } else {
                i = this.mSystemInsets.b;
            }
            ch0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < ol.M(40.0f)) {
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
        return e9d.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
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
        kra kraVar = this.simpleMenuOverlay;
        if (kraVar != null) {
            kraVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            hib lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            gib gibVar = lastStoryViewer.A0;
            if (gibVar != null) {
                gibVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!be6.a(lastStoryViewer.B0)) {
                yd6 yd6Var = lastStoryViewer.E0;
                if (yd6Var != null) {
                    yd6Var.e(0L, null);
                }
                xd6 xd6Var = lastStoryViewer.B0;
                if (xd6Var != null) {
                    if (xd6Var.n) {
                        xd6Var.d();
                    } else {
                        xd6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            ck9 ck9Var = lastStoryViewer.u1;
            if (ck9Var != null) {
                ck9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<xg0> arrayList = this.sheetsStack;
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
            hib lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.x() != null) {
                lastStoryViewer.x().e1(false);
            }
            ck9 ck9Var = lastStoryViewer.u1;
            if (ck9Var != null) {
                ck9Var.a(false);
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
        mc9 mc9Var;
        int i;
        View createView = createView(context);
        mc9 listViewForSimpleGlass = getListViewForSimpleGlass();
        y3a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            mc9Var = listViewForSimpleGlass;
        } else {
            mc9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = mc9Var;
        if (mc9Var != null && (createView instanceof FrameLayout)) {
            ch0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                stb stbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new bh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                e25 e25Var = baseSimpleGlass.a;
                e25Var.getClass();
                scrollViewForSimpleGlass.M.add(new y15(e25Var, scrollViewForSimpleGlass));
                z15 z15Var = new z15(e25Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(z15Var)) {
                    scrollViewForSimpleGlass.K.add(z15Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, stbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            bra braVar = this.simpleActionBar;
            if (braVar != null && braVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, ol.m);
            } else {
                i = this.mSystemInsets.b;
            }
            ch0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = tye.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        ro5 ro5Var;
        if (allowPresentFragment() && (ro5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ro5Var;
            actionBarLayout.getClass();
            oo5 oo5Var = new oo5(eVar);
            oo5Var.b = z;
            oo5Var.c = z2;
            oo5Var.d = true;
            oo5Var.e = false;
            oo5Var.f = null;
            if (actionBarLayout.R(oo5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        ro5 ro5Var;
        if (allowPresentFragment() && (ro5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ro5Var;
            actionBarLayout.getClass();
            oo5 oo5Var = new oo5(eVar);
            oo5Var.e = true;
            if (actionBarLayout.R(oo5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        ro5 ro5Var;
        if (allowPresentFragment() && (ro5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ro5Var;
            actionBarLayout.getClass();
            oo5 oo5Var = new oo5(eVar);
            oo5Var.e = true;
            oo5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(oo5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        ro5 ro5Var;
        if (!this.isFinished && (ro5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) ro5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(xg0 xg0Var) {
        ArrayList<xg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(xg0Var);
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
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ro5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                ol.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(p21 p21Var) {
        this.bulletinDelegate = p21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            knb.g("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null) {
            ro5Var.setFragmentPanTranslationOffset(i);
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
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                xg0 xg0Var = this.sheetsStack.get(i2);
                if (xg0Var != null) {
                    xg0Var.g(i);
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
            if (ol.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            ol.i3(parentActivity, z);
            ro5 ro5Var = this.parentLayout;
            if (ro5Var != null) {
                ro5Var.setNavigationBarColor(i);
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
            e25 e25Var = this.glassEngine;
            RectF rectF2 = e25Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    e25Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                e25Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(ro5 ro5Var) {
        boolean z;
        ro5 ro5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != ro5Var) {
            this.parentLayout = ro5Var;
            if (ro5Var != null && ((ActionBarLayout) ro5Var).f) {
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
                        ve4.g(e, true);
                    }
                }
                ro5 ro5Var3 = this.parentLayout;
                if (ro5Var3 != null && ro5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                ro5 ro5Var4 = this.parentLayout;
                if (ro5Var4 != null && ro5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (ro5Var2 = this.parentLayout) != null && ro5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                ol.C2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    bra createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new vg0(this, (byte) 0));
                    return;
                }
                return;
            }
            ro5 ro5Var5 = this.parentLayout;
            if (ro5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(ro5Var5.getView().getContext());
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

    public void setPreviewDelegate(zg0 zg0Var) {
        this.previewDelegate = zg0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(stb stbVar) {
        this.resourceProvider = stbVar;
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

    public void setupBulletinGlass(t31 t31Var) {
        float f;
        x21 x21Var = t31Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && x21Var != null && x21Var.canHaveGlassBackground()) {
            final gm0 c = this.simpleGlass.c.c(x21Var, null, false);
            c.q(i0e.c(getResourceProvider()));
            if (t31Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(ol.M(f));
            x21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    e25 e25Var = e.this.glassEngine;
                    ArrayList arrayList = e25Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((d25) arrayList.get(size)).b == c && ((d25) arrayList.remove(size)).i) {
                            e25Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public ro5[] showAsSheet(e eVar, yg0 yg0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        ro5[] ro5VarArr = {new lo5(getParentActivity(), new m0(r7, (byte) 29))};
        ro5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(ro5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), yg0Var, ro5VarArr, eVar, r7);
        ky0[] ky0VarArr = {dVar};
        if (yg0Var != null) {
            dVar.n0(false);
            ky0VarArr[0].T0 = yg0Var.a;
        }
        ky0 ky0Var = ky0VarArr[0];
        eVar.parentDialog = ky0Var;
        ky0Var.Q0 = true;
        ky0Var.show();
        return ro5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        ro5 ro5Var;
        if (dialog != null && (ro5Var = this.parentLayout) != null && !((ActionBarLayout) ro5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<xg0> arrayList = this.sheetsStack;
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
                    ve4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new of(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && (activity = (actionBarLayout = (ActionBarLayout) ro5Var).R0) != null) {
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
                xg0 xg0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                xg0Var.b(z);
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
        ro5 ro5Var;
        if (this.isFinished || (ro5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) ro5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        ro5 ro5Var;
        return allowPresentFragment() && (ro5Var = this.parentLayout) != null && ((ActionBarLayout) ro5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        ro5 ro5Var;
        return allowPresentFragment() && (ro5Var = this.parentLayout) != null && ((ActionBarLayout) ro5Var).S(eVar);
    }

    public boolean presentFragment(oo5 oo5Var) {
        ro5 ro5Var;
        return allowPresentFragment() && (ro5Var = this.parentLayout) != null && ((ActionBarLayout) ro5Var).R(oo5Var);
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

    public hib getOrCreateStoryViewer() {
        ArrayList<xg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        hib hibVar = (arrayList.isEmpty() || !(z00.g(1, this.sheetsStack) instanceof hib)) ? null : (hib) z00.g(1, this.sheetsStack);
        if (hibVar == null) {
            hibVar = new hib(this);
            ro5 ro5Var = this.parentLayout;
            if (ro5Var != null && ((ActionBarLayout) ro5Var).b) {
                hibVar.r1 = true;
            }
            this.sheetsStack.add(hibVar);
            updateSheetsVisibility();
        }
        return hibVar;
    }

    public ro5[] showAsSheet(e eVar) {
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
