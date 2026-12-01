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
    private d21 bulletinDelegate;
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
    protected wn5 parentLayout;
    private mg0 previewDelegate;
    private boolean removingFromStack;
    protected atb resourceProvider;
    public ArrayList<kg0> sheetsStack;
    protected lqa simpleActionBar;
    private pg0 simpleGlass;
    private uqa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = dgc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final j15 glassEngine = new j15();
    private final atb themedColors = new fd(this, (byte) 1);
    protected kt5 mSystemInsets = kt5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new jg0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        a44 v;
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
        a44 v;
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

    public void addSheet(kg0 kg0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        ohb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = kg0Var;
            kg0Var.n(new ga8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(kg0Var);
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
                kg0 kg0Var = this.sheetsStack.get(i);
                if (kg0Var != null && kg0Var.x()) {
                    gl.C2(kg0Var.d());
                    bVar.addView(kg0Var.d());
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
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<kg0> arrayList2 = this.sheetsStack;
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
                    zd4.g(e, true);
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
                    zd4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            gl.C2(lqaVar);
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
        uqa uqaVar = this.simpleMenuOverlay;
        if (uqaVar != null && uqaVar.I) {
            if (z) {
                uqaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<kg0> arrayList = this.sheetsStack;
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
        wn5 wn5Var;
        a aVar = new a(context, getResourceProvider());
        cub.h(etb.s8, this.themedColors, aVar);
        cub.l(aVar, 3, etb.t8, this.themedColors);
        cub.a(aVar, etb.z8, this.themedColors, true);
        cub.l(aVar, 1, etb.v8, this.themedColors);
        cub.b(aVar, etb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((wn5Var = this.parentLayout) == null || !((ActionBarLayout) wn5Var).T0)) {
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
            if ((getLastSheet() instanceof rw) && getLastSheet().s()) {
                return ((rw) getLastSheet()).L;
            }
            wn5 wn5Var = this.parentLayout;
            if ((wn5Var instanceof ActionBarLayout) && ((ActionBarLayout) wn5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof rw)) {
                rw rwVar = (rw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (rwVar.s()) {
                    return rwVar.L;
                }
            }
        }
        o oVar = new o(this);
        rw rwVar2 = oVar.L;
        addSheet(rwVar2);
        ey0.a(rwVar2);
        return oVar;
    }

    public ohb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        ohb ohbVar = new ohb(this);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).b) {
            ohbVar.r1 = true;
        }
        this.sheetsStack.add(ohbVar);
        updateSheetsVisibility();
        return ohbVar;
    }

    public lqa createSimpleActionBar(Context context) {
        wn5 wn5Var;
        lqa lqaVar = new lqa(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((wn5Var = this.parentLayout) == null || !((ActionBarLayout) wn5Var).T0)) {
            return lqaVar;
        }
        lqaVar.setOccupyStatusBar(false);
        return lqaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                kg0 kg0Var = this.sheetsStack.get(i);
                if (kg0Var != null && kg0Var.x()) {
                    gl.C2(kg0Var.d());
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
            zd4.g(e, true);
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
        mg0 mg0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (mg0Var = this.previewDelegate) != null) {
            ((qj3) ((tj9) mg0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null) {
            ((ActionBarLayout) wn5Var).t();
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
        if ((getLastSheet() instanceof rw) && getLastSheet().s()) {
            return ((rw) getLastSheet()).L;
        }
        wn5 wn5Var = this.parentLayout;
        if ((wn5Var instanceof ActionBarLayout) && ((ActionBarLayout) wn5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof rw)) {
            rw rwVar = (rw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (rwVar.s()) {
                return rwVar.L;
            }
            return null;
        }
        return null;
    }

    public rn5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public pg0 getBaseSimpleGlass() {
        pg0 pg0Var = this.simpleGlass;
        if (pg0Var == null) {
            pg0 pg0Var2 = new pg0(this.glassEngine, new h6(this, (byte) 4));
            this.simpleGlass = pg0Var2;
            return pg0Var2;
        }
        return pg0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public d21 getBulletinDelegate() {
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

    public pw2 getContactsController() {
        return pw2.r(getAccountInstance().a);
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

    public ru3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return ru3.b;
        }
        return ru3.a;
    }

    public ud4 getFileLoader() {
        return ud4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && wn5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public cy4 getGiftAuctionsController() {
        return cy4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) wn5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public kg0 getLastSheet() {
        ArrayList<kg0> arrayList = this.sheetsStack;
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

    public ohb getLastStoryViewer() {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof ohb) && this.sheetsStack.get(size).s()) {
                    return (ohb) this.sheetsStack.get(size);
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

    public ub9 getListViewForSimpleGlass() {
        return null;
    }

    public og6 getLocationController() {
        return og6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public nv6 getMediaDataController() {
        return nv6.d0(getAccountInstance().a);
    }

    public fg7 getMessagesController() {
        return fg7.s1(getAccountInstance().a);
    }

    public vi7 getMessagesStorage() {
        return vi7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = etb.v0(etb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                kg0 kg0Var = this.sheetsStack.get(i);
                if (kg0Var.x()) {
                    v0 = kg0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public or7 getNotificationCenter() {
        return or7.f(getAccountInstance().a);
    }

    public pt7 getNotificationsController() {
        return pt7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public ohb getOrCreateStoryViewer(int i) {
        ohb ohbVar;
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        ohb ohbVar2 = null;
        if (!arrayList.isEmpty() && (m00.g(1, this.sheetsStack) instanceof ohb)) {
            ohbVar = (ohb) m00.g(1, this.sheetsStack);
        } else {
            ohbVar = null;
        }
        if (ohbVar != null && ohbVar.h != i) {
            ohbVar.o(true);
            removeSheet(ohbVar);
        } else {
            ohbVar2 = ohbVar;
        }
        if (ohbVar2 == null) {
            ohb ohbVar3 = new ohb(this);
            wn5 wn5Var = this.parentLayout;
            if (wn5Var != null && ((ActionBarLayout) wn5Var).b) {
                ohbVar3.r1 = true;
            }
            this.sheetsStack.add(ohbVar3);
            updateSheetsVisibility();
            return ohbVar3;
        }
        return ohbVar2;
    }

    public Activity getParentActivity() {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null) {
            return wn5Var.getParentActivity();
        }
        return null;
    }

    public wn5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public atb getResourceProvider() {
        return this.resourceProvider;
    }

    public i3a getScrollViewForSimpleGlass() {
        return null;
    }

    public r2a getSecretChatHelper() {
        return r2a.i(getAccountInstance().a);
    }

    public oca getSendMessagesHelper() {
        return oca.B(getAccountInstance().a);
    }

    public lqa getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public uqa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            lqa lqaVar = this.simpleActionBar;
            if (lqaVar != null && (lqaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        uqa uqaVar = this.simpleMenuOverlay;
        if (uqaVar == null || uqaVar.getParent() != viewGroup) {
            uqa uqaVar2 = this.simpleMenuOverlay;
            if (uqaVar2 != null) {
                uqaVar2.a(false);
                gl.C2(this.simpleMenuOverlay);
            }
            uqa uqaVar3 = new uqa(viewGroup.getContext());
            this.simpleMenuOverlay = uqaVar3;
            viewGroup.addView(uqaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<eub> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return etb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return etb.P0(str);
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
        return etb.T0(str);
    }

    public dgc getUserConfig() {
        return dgc.h(getAccountInstance().a);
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
        ArrayList<kg0> arrayList = this.sheetsStack;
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
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && wn5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || etb.B0().o()) {
                atb resourceProvider = getResourceProvider();
                int i = etb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = etb.w8;
                } else if (this.simpleActionBar != null) {
                    i = etb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.g(i);
                } else {
                    w0 = etb.w0(null, i, true);
                }
                if (yn2.h(w0) <= 0.699999988079071d) {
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
                kg0 kg0Var = this.sheetsStack.get(i);
                if ((kg0Var instanceof ohb) && view == ((ohb) kg0Var).s) {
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
                lqa lqaVar = this.simpleActionBar;
                if (lqaVar != null) {
                    title = lqaVar.getTitle();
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
            zd4.g(e, true);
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
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            lqaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !gl.P1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (etb.w0(null, etb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            gl.l3(parentActivity, z);
        }
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                kg0 kg0Var = this.sheetsStack.get(size);
                kg0Var.b(false);
                kg0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public f8d onInsetsInternal(View view, f8d f8dVar) {
        int i;
        int i2 = 0;
        kt5 I0 = gl.I0(f8dVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            lqa lqaVar = this.simpleActionBar;
            if (lqaVar != null && lqaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, gl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            pg0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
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
        return f8d.b;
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
        uqa uqaVar = this.simpleMenuOverlay;
        if (uqaVar != null) {
            uqaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            ohb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            nhb nhbVar = lastStoryViewer.A0;
            if (nhbVar != null) {
                nhbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!gd6.a(lastStoryViewer.B0)) {
                dd6 dd6Var = lastStoryViewer.E0;
                if (dd6Var != null) {
                    dd6Var.e(0L, null);
                }
                cd6 cd6Var = lastStoryViewer.B0;
                if (cd6Var != null) {
                    if (cd6Var.n) {
                        cd6Var.d();
                    } else {
                        cd6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            mj9 mj9Var = lastStoryViewer.u1;
            if (mj9Var != null) {
                mj9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<kg0> arrayList = this.sheetsStack;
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
            ohb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().c1(false);
            }
            mj9 mj9Var = lastStoryViewer.u1;
            if (mj9Var != null) {
                mj9Var.a(false);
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
        ub9 ub9Var;
        int i;
        View createView = createView(context);
        ub9 listViewForSimpleGlass = getListViewForSimpleGlass();
        i3a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            ub9Var = listViewForSimpleGlass;
        } else {
            ub9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = ub9Var;
        if (ub9Var != null && (createView instanceof FrameLayout)) {
            pg0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                atb atbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new og0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                j15 j15Var = baseSimpleGlass.a;
                j15Var.getClass();
                scrollViewForSimpleGlass.M.add(new d15(j15Var, scrollViewForSimpleGlass));
                e15 e15Var = new e15(j15Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(e15Var)) {
                    scrollViewForSimpleGlass.K.add(e15Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, atbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            lqa lqaVar = this.simpleActionBar;
            if (lqaVar != null && lqaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, gl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            pg0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = vxe.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        wn5 wn5Var;
        if (allowPresentFragment() && (wn5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) wn5Var;
            actionBarLayout.getClass();
            tn5 tn5Var = new tn5(eVar);
            tn5Var.b = z;
            tn5Var.c = z2;
            tn5Var.d = true;
            tn5Var.e = false;
            tn5Var.f = null;
            if (actionBarLayout.R(tn5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        wn5 wn5Var;
        if (allowPresentFragment() && (wn5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) wn5Var;
            actionBarLayout.getClass();
            tn5 tn5Var = new tn5(eVar);
            tn5Var.e = true;
            if (actionBarLayout.R(tn5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        wn5 wn5Var;
        if (allowPresentFragment() && (wn5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) wn5Var;
            actionBarLayout.getClass();
            tn5 tn5Var = new tn5(eVar);
            tn5Var.e = true;
            tn5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(tn5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        wn5 wn5Var;
        if (!this.isFinished && (wn5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) wn5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(kg0 kg0Var) {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(kg0Var);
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
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) wn5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                gl.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(d21 d21Var) {
        this.bulletinDelegate = d21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            rmb.g("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null) {
            wn5Var.setFragmentPanTranslationOffset(i);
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
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            lqaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                kg0 kg0Var = this.sheetsStack.get(i2);
                if (kg0Var != null) {
                    kg0Var.g(i);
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
            wn5 wn5Var = this.parentLayout;
            if (wn5Var != null) {
                wn5Var.setNavigationBarColor(i);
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
            j15 j15Var = this.glassEngine;
            RectF rectF2 = j15Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    j15Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                j15Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(wn5 wn5Var) {
        boolean z;
        wn5 wn5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != wn5Var) {
            this.parentLayout = wn5Var;
            if (wn5Var != null && ((ActionBarLayout) wn5Var).f) {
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
                        zd4.g(e, true);
                    }
                }
                wn5 wn5Var3 = this.parentLayout;
                if (wn5Var3 != null && wn5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                wn5 wn5Var4 = this.parentLayout;
                if (wn5Var4 != null && wn5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (wn5Var2 = this.parentLayout) != null && wn5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                gl.C2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    lqa createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new ig0(this, (byte) 0));
                    return;
                }
                return;
            }
            wn5 wn5Var5 = this.parentLayout;
            if (wn5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(wn5Var5.getView().getContext());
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

    public void setPreviewDelegate(mg0 mg0Var) {
        this.previewDelegate = mg0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(atb atbVar) {
        this.resourceProvider = atbVar;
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

    public void setupBulletinGlass(h31 h31Var) {
        float f;
        l21 l21Var = h31Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && l21Var != null && l21Var.canHaveGlassBackground()) {
            final ul0 c = this.simpleGlass.c.c(l21Var, null, false);
            c.q(izd.c(getResourceProvider()));
            if (h31Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(gl.M(f));
            l21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    j15 j15Var = e.this.glassEngine;
                    ArrayList arrayList = j15Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((i15) arrayList.get(size)).b == c && ((i15) arrayList.remove(size)).i) {
                            j15Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public wn5[] showAsSheet(e eVar, lg0 lg0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        wn5[] wn5VarArr = {new qn5(getParentActivity(), new m0(r7, (byte) 29))};
        wn5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(wn5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), lg0Var, wn5VarArr, eVar, r7);
        yx0[] yx0VarArr = {dVar};
        if (lg0Var != null) {
            dVar.n0(false);
            yx0VarArr[0].T0 = lg0Var.a;
        }
        yx0 yx0Var = yx0VarArr[0];
        eVar.parentDialog = yx0Var;
        yx0Var.Q0 = true;
        yx0Var.show();
        return wn5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        wn5 wn5Var;
        if (dialog != null && (wn5Var = this.parentLayout) != null && !((ActionBarLayout) wn5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<kg0> arrayList = this.sheetsStack;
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
                    zd4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new ff(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && (activity = (actionBarLayout = (ActionBarLayout) wn5Var).R0) != null) {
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
                kg0 kg0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                kg0Var.b(z);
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
        wn5 wn5Var;
        if (this.isFinished || (wn5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) wn5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        wn5 wn5Var;
        return allowPresentFragment() && (wn5Var = this.parentLayout) != null && ((ActionBarLayout) wn5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        wn5 wn5Var;
        return allowPresentFragment() && (wn5Var = this.parentLayout) != null && ((ActionBarLayout) wn5Var).S(eVar);
    }

    public boolean presentFragment(tn5 tn5Var) {
        wn5 wn5Var;
        return allowPresentFragment() && (wn5Var = this.parentLayout) != null && ((ActionBarLayout) wn5Var).R(tn5Var);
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

    public ohb getOrCreateStoryViewer() {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        ohb ohbVar = (arrayList.isEmpty() || !(m00.g(1, this.sheetsStack) instanceof ohb)) ? null : (ohb) m00.g(1, this.sheetsStack);
        if (ohbVar == null) {
            ohbVar = new ohb(this);
            wn5 wn5Var = this.parentLayout;
            if (wn5Var != null && ((ActionBarLayout) wn5Var).b) {
                ohbVar.r1 = true;
            }
            this.sheetsStack.add(ohbVar);
            updateSheetsVisibility();
        }
        return ohbVar;
    }

    public wn5[] showAsSheet(e eVar) {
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
