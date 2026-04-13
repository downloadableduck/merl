package org.merl.merl.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.merl.merl.Merl;

import static org.merl.merl.Init.MOD_ID;
import static org.merl.merl.Merl.MERL_GUN;

public class MerlRenderer extends HumanoidMobRenderer<@NotNull Merl, @NotNull SkeletonRenderState, @NotNull MerlModel> {

    static final ModelLayerLocation MERL_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "merl"), "main");

    public MerlRenderer(EntityRendererProvider.Context context) {
        super(context, new MerlModel(context.bakeLayer(MERL_LOCATION)), 0.75f);
        this.addLayer(new ItemInHandLayer<>(this));
    }

    @Override
    public @NotNull Identifier getTextureLocation(SkeletonRenderState state) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "textures/entity/merl/merl.png");
    }

    @Override
    public SkeletonRenderState createRenderState() {
        return new SkeletonRenderState();
    }

    @Override
    public void extractRenderState(Merl merl, SkeletonRenderState state, float f) {
        super.extractRenderState(merl, state, f);
        state.isUsingItem = true;
        state.rightArmPose = HumanoidModel.ArmPose.BOW_AND_ARROW;
        state.isHoldingBow = true;
        state.rightHandItemStack = new ItemStack(MERL_GUN);
    }
}
