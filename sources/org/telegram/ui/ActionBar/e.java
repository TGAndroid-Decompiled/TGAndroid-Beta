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
    protected ir5 parentLayout;
    private lh0 previewDelegate;
    private boolean removingFromStack;
    protected cyb resourceProvider;
    public ArrayList<jh0> sheetsStack;
    protected eva simpleActionBar;
    private qva simpleButtonMenuHost;
    private oh0 simpleGlass;
    private nva simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = ilc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final o45 glassEngine = new o45();
    private final cyb themedColors = new zd(this, (byte) 1);
    protected xw5 mSystemInsets = xw5.e;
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
        smb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = jh0Var;
            jh0Var.n(new qe8(lastStoryViewer, (byte) 3));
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
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            bm.E2(evaVar);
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
        nva nvaVar = this.simpleMenuOverlay;
        if (nvaVar != null && nvaVar.I) {
            if (z) {
                nvaVar.a(true);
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
        ir5 ir5Var;
        a aVar = new a(context, getResourceProvider());
        izb.h(gyb.m8, this.themedColors, aVar);
        izb.l(aVar, 3, gyb.n8, this.themedColors);
        izb.a(aVar, gyb.t8, this.themedColors, true);
        izb.l(aVar, 1, gyb.p8, this.themedColors);
        izb.b(aVar, gyb.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((ir5Var = this.parentLayout) == null || !((ActionBarLayout) ir5Var).T0)) {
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
            ir5 ir5Var = this.parentLayout;
            if ((ir5Var instanceof ActionBarLayout) && ((ActionBarLayout) ir5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof px)) {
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

    public smb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        smb smbVar = new smb(this);
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).b) {
            smbVar.r1 = true;
        }
        this.sheetsStack.add(smbVar);
        updateSheetsVisibility();
        return smbVar;
    }

    public eva createSimpleActionBar(Context context) {
        ir5 ir5Var;
        eva evaVar = new eva(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((ir5Var = this.parentLayout) == null || !((ActionBarLayout) ir5Var).T0)) {
            return evaVar;
        }
        evaVar.setOccupyStatusBar(false);
        return evaVar;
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
            ((gl3) ((wn9) lh0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null) {
            ((ActionBarLayout) ir5Var).s();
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
        ir5 ir5Var = this.parentLayout;
        if ((ir5Var instanceof ActionBarLayout) && ((ActionBarLayout) ir5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof px)) {
            px pxVar = (px) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
            if (pxVar.s()) {
                return pxVar.L;
            }
            return null;
        }
        return null;
    }

    public dr5 getBackButtonState() {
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
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ir5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public h05 getGiftAuctionsController() {
        return h05.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ir5Var;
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

    public smb getLastStoryViewer() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof smb) && this.sheetsStack.get(size).s()) {
                    return (smb) this.sheetsStack.get(size);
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

    public gg9 getListViewForSimpleGlass() {
        return null;
    }

    public ek6 getLocationController() {
        return ek6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.y();
    }

    public sy6 getMediaDataController() {
        return sy6.d0(getAccountInstance().a);
    }

    public oj7 getMessagesController() {
        return oj7.s1(getAccountInstance().a);
    }

    public cm7 getMessagesStorage() {
        return cm7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = gyb.u0(gyb.U6, getResourceProvider());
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

    public uv7 getNotificationCenter() {
        return uv7.f(getAccountInstance().a);
    }

    public sx7 getNotificationsController() {
        return sx7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public smb getOrCreateStoryViewer(int i) {
        smb smbVar;
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        smb smbVar2 = null;
        if (!arrayList.isEmpty() && (o40.h(1, this.sheetsStack) instanceof smb)) {
            smbVar = (smb) o40.h(1, this.sheetsStack);
        } else {
            smbVar = null;
        }
        if (smbVar != null && smbVar.h != i) {
            smbVar.o(true);
            removeSheet(smbVar);
        } else {
            smbVar2 = smbVar;
        }
        if (smbVar2 == null) {
            smb smbVar3 = new smb(this);
            ir5 ir5Var = this.parentLayout;
            if (ir5Var != null && ((ActionBarLayout) ir5Var).b) {
                smbVar3.r1 = true;
            }
            this.sheetsStack.add(smbVar3);
            updateSheetsVisibility();
            return smbVar3;
        }
        return smbVar2;
    }

    public Activity getParentActivity() {
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null) {
            return ir5Var.getParentActivity();
        }
        return null;
    }

    public ir5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public cyb getResourceProvider() {
        return this.resourceProvider;
    }

    public m7a getScrollViewForSimpleGlass() {
        return null;
    }

    public v6a getSecretChatHelper() {
        return v6a.i(getAccountInstance().a);
    }

    public tga getSendMessagesHelper() {
        return tga.B(getAccountInstance().a);
    }

    public eva getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public nva getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            eva evaVar = this.simpleActionBar;
            if (evaVar != null && (evaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        nva nvaVar = this.simpleMenuOverlay;
        if (nvaVar == null || nvaVar.getParent() != viewGroup) {
            nva nvaVar2 = this.simpleMenuOverlay;
            if (nvaVar2 != null) {
                nvaVar2.a(false);
                bm.E2(this.simpleMenuOverlay);
            }
            nva nvaVar3 = new nva(viewGroup.getContext());
            this.simpleMenuOverlay = nvaVar3;
            viewGroup.addView(nvaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<kzb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return gyb.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return gyb.P0(str);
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
        return gyb.U0(str);
    }

    public ilc getUserConfig() {
        return ilc.h(getAccountInstance().a);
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
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ir5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || gyb.A0().o()) {
                cyb resourceProvider = getResourceProvider();
                int i = gyb.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = gyb.q8;
                } else if (this.simpleActionBar != null) {
                    i = gyb.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = gyb.v0(null, i, true);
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
                if ((jh0Var instanceof smb) && view == ((smb) jh0Var).s) {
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
                eva evaVar = this.simpleActionBar;
                if (evaVar != null) {
                    title = evaVar.getTitle();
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
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !bm.R1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (gyb.v0(null, gyb.m8, false) == -1) {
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

    public rdd onInsetsInternal(View view, rdd rddVar) {
        int i;
        int i2 = 0;
        xw5 I0 = bm.I0(rddVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            eva evaVar = this.simpleActionBar;
            if (evaVar != null && evaVar.getOccupyStatusBar()) {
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
        return rdd.b;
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
        nva nvaVar = this.simpleMenuOverlay;
        if (nvaVar != null) {
            nvaVar.a(false);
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
            smb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            rmb rmbVar = lastStoryViewer.A0;
            if (rmbVar != null) {
                rmbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!wg6.a(lastStoryViewer.B0)) {
                tg6 tg6Var = lastStoryViewer.E0;
                if (tg6Var != null) {
                    tg6Var.e(0L, null);
                }
                sg6 sg6Var = lastStoryViewer.B0;
                if (sg6Var != null) {
                    if (sg6Var.n) {
                        sg6Var.d();
                    } else {
                        sg6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            pn9 pn9Var = lastStoryViewer.u1;
            if (pn9Var != null) {
                pn9Var.b();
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
            smb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().W0(false);
            }
            pn9 pn9Var = lastStoryViewer.u1;
            if (pn9Var != null) {
                pn9Var.a(false);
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
        gg9 gg9Var;
        int i;
        View createView = createView(context);
        gg9 listViewForSimpleGlass = getListViewForSimpleGlass();
        m7a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            gg9Var = listViewForSimpleGlass;
        } else {
            gg9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = gg9Var;
        if (gg9Var != null && (createView instanceof FrameLayout)) {
            oh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                cyb cybVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new nh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                o45 o45Var = baseSimpleGlass.a;
                o45Var.getClass();
                scrollViewForSimpleGlass.M.add(new i45(o45Var, scrollViewForSimpleGlass));
                j45 j45Var = new j45(o45Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(j45Var)) {
                    scrollViewForSimpleGlass.K.add(j45Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, cybVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            eva evaVar = this.simpleActionBar;
            if (evaVar != null && evaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, bm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            oh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = l3f.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        ir5 ir5Var;
        if (allowPresentFragment() && (ir5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ir5Var;
            actionBarLayout.getClass();
            fr5 fr5Var = new fr5(eVar);
            fr5Var.b = z;
            fr5Var.c = z2;
            fr5Var.d = true;
            fr5Var.e = false;
            fr5Var.f = null;
            if (actionBarLayout.Q(fr5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        ir5 ir5Var;
        if (allowPresentFragment() && (ir5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ir5Var;
            actionBarLayout.getClass();
            fr5 fr5Var = new fr5(eVar);
            fr5Var.e = true;
            if (actionBarLayout.Q(fr5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        ir5 ir5Var;
        if (allowPresentFragment() && (ir5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ir5Var;
            actionBarLayout.getClass();
            fr5 fr5Var = new fr5(eVar);
            fr5Var.e = true;
            fr5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.Q(fr5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        ir5 ir5Var;
        if (!this.isFinished && (ir5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) ir5Var).b0(this, z);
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
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) ir5Var;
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
            vrb.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null) {
            ir5Var.setFragmentPanTranslationOffset(i);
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
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.setOccupyStatusBar(!this.inPreviewMode);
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
            ir5 ir5Var = this.parentLayout;
            if (ir5Var != null) {
                ir5Var.setNavigationBarColor(i);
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
            o45 o45Var = this.glassEngine;
            RectF rectF2 = o45Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    o45Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                o45Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(ir5 ir5Var) {
        boolean z;
        ir5 ir5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != ir5Var) {
            this.parentLayout = ir5Var;
            if (ir5Var != null && ((ActionBarLayout) ir5Var).f) {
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
                ir5 ir5Var3 = this.parentLayout;
                if (ir5Var3 != null && ir5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                ir5 ir5Var4 = this.parentLayout;
                if (ir5Var4 != null && ir5Var4.getView().getContext() != this.actionBar.getContext()) {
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
            if (this.simpleActionBar != null && (ir5Var2 = this.parentLayout) != null && ir5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                bm.E2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    eva createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 0));
                    return;
                }
                return;
            }
            ir5 ir5Var5 = this.parentLayout;
            if (ir5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(ir5Var5.getView().getContext());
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

    public void setResourceProvider(cyb cybVar) {
        this.resourceProvider = cybVar;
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
            c.q(u4e.c(getResourceProvider()));
            if (e41Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(bm.M(f));
            i31Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    o45 o45Var = e.this.glassEngine;
                    ArrayList arrayList = o45Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((n45) arrayList.get(size)).b == c && ((n45) arrayList.remove(size)).i) {
                            o45Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public ir5[] showAsSheet(e eVar, kh0 kh0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        ir5[] ir5VarArr = {new cr5(getParentActivity(), new m0(r8, (byte) 29))};
        ir5VarArr[0].setIsSheet(true);
        LaunchActivity.I1.Q.add(ir5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), kh0Var, eVar.isSupportEdgeToEdge(), eVar, ir5VarArr, r8);
        vy0[] vy0VarArr = {dVar};
        if (kh0Var != null) {
            dVar.n0(false);
            vy0VarArr[0].T0 = kh0Var.a;
        }
        vy0 vy0Var = vy0VarArr[0];
        eVar.parentDialog = vy0Var;
        vy0Var.Q0 = true;
        vy0Var.show();
        return ir5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        ir5 ir5Var;
        if (dialog != null && (ir5Var = this.parentLayout) != null && !((ActionBarLayout) ir5Var).y()) {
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
        nva simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.I) {
                return true;
            }
            qva qvaVar = this.simpleButtonMenuHost;
            if (qvaVar == null) {
                qvaVar = new qva(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = qvaVar;
            }
            qva qvaVar2 = qvaVar;
            if (!qvaVar.f) {
                qvaVar.e = view;
            }
            boolean z2 = qvaVar2.f;
            if (!z2) {
                qvaVar2.n = z;
            }
            if (!z2) {
                qvaVar2.r = rectF;
                qvaVar2.s = i;
                qvaVar2.w = i2;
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
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && (activity = (actionBarLayout = (ActionBarLayout) ir5Var).R0) != null) {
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
        ir5 ir5Var;
        if (this.isFinished || (ir5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) ir5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        ir5 ir5Var;
        return allowPresentFragment() && (ir5Var = this.parentLayout) != null && ((ActionBarLayout) ir5Var).S(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        ir5 ir5Var;
        return allowPresentFragment() && (ir5Var = this.parentLayout) != null && ((ActionBarLayout) ir5Var).R(eVar);
    }

    public boolean presentFragment(fr5 fr5Var) {
        ir5 ir5Var;
        return allowPresentFragment() && (ir5Var = this.parentLayout) != null && ((ActionBarLayout) ir5Var).Q(fr5Var);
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

    public smb getOrCreateStoryViewer() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        smb smbVar = (arrayList.isEmpty() || !(o40.h(1, this.sheetsStack) instanceof smb)) ? null : (smb) o40.h(1, this.sheetsStack);
        if (smbVar == null) {
            smbVar = new smb(this);
            ir5 ir5Var = this.parentLayout;
            if (ir5Var != null && ((ActionBarLayout) ir5Var).b) {
                smbVar.r1 = true;
            }
            this.sheetsStack.add(smbVar);
            updateSheetsVisibility();
        }
        return smbVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, v06 v06Var, boolean z) {
        showSimpleMenu(view, v06Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, v06 v06Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = v06Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            v06Var.p = new hh0(this, (byte) 0);
        } else {
            v06Var.c0();
        }
    }

    public ir5[] showAsSheet(e eVar) {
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
