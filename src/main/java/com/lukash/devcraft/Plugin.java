package com.lukash.devcraft;

import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;



public class Plugin extends JavaPlugin
{
  private static final Logger LOGGER=Logger.getLogger("devcraft");

  @Override
  public void onEnable()
  {
    LOGGER.info("DevCraft plugin enabled");
  }

  @Override
  public void onDisable()
  {
    LOGGER.info("DevCraft plugin disabled");
  }
}
