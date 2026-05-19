package com.nexa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class UserManagementPage2 extends BasePage {
     private By userManButton = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[2]/div/div/button[1]");
     private By addUserButton = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div/div[1]/div[2]/button");
     private By addUserForm = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div");
     private By addUserSteps = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div/div[1]");
     private By fullNameTag = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div/div[2]/div/div[1]/div/div[1]/div[1]");
     private By contactTag = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div/div[2]/div/div[1]/div/div[2]/div[1]");
     private By accessTag = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div/div[2]/div/div[1]/div/div[3]/div[1]");
     private By selectProject = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/div/span");
     private By selectButton = By.xpath("//button[@type='button' and contains(.,'Select All')]");
     private By unselectButton = By.xpath("//button[@type='button' and contains(.,'Unselect All')]");
     private By nextButton = By.xpath("//button[@type='button' and contains(.,'Next')]");
     private By firstNameInput = By.cssSelector("input[name='firstName']");
     private By middleNameInput = By.cssSelector("input[name='middleName']");
     private By lastNameInput = By.cssSelector("input[name='lastName']");
     private By suffixInput = By.cssSelector("input[name='suffix']");
     private By emailAdInput = By.cssSelector("input[name='emailAddress']");
     private By contactNumInput = By.cssSelector("input[name='contactNumber']");
     private By categoryDropdown = By.xpath("//label[contains(.,'User Type Category')]/following::input[@role='combobox'][1]");
     private By categoryChoice = By.xpath("//li[normalize-space()='Admin Client (Full Regression)']");
     private By categoryButton = By.xpath("//label[contains(.,'User Type Category')]/following::button[@title='Open'][1]");
     private By typeButton =  By.xpath("//li[normalize-space()='Admin Client (Full Regression)']");
     private By typeChoice = By.xpath("//li[normalize-space()='ADMINISTRATOR']");
     private By categoryOption = By.xpath("//p[contains(text(),'Admin Client(Full Regression)')]");
     private By typeDropdown = By.xpath("//label[contains(.,'User Type') and not(contains(.,'Category'))]/following::input[@role='combobox'][1]");
     private By overview = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div[2]/div/div[2]/div");
     private By saveButon =  By.cssSelector("button[type='submit']");
     private By userInformation = By.xpath("//*[@id=\"root\"]/div[2]/main/div/div/div[3]/div/div/div/div");
     public void openUserManPage(){
          waitForClickable(userManButton).click();
     }public void clickAddUser(){
          waitForClickable(addUserButton).click();
     }
     public boolean isAddUserFormDisplayed(){
         return waitForClickable(addUserForm).isDisplayed();
     }
     public boolean isAddUserButtonDisplayed(){
          return waitForVisible(addUserForm).isDisplayed();
     }
     public boolean isAddUserStepsDisplayed(){
          return waitForVisible(addUserSteps).isDisplayed();
     }
     public void enterFirstname(String firstname){
          WebElement field = waitForVisible(firstNameInput);
          field.clear();
          field.sendKeys(firstname);
     }
     public void enterMiddlename(String middleName){
          WebElement field = waitForVisible(middleNameInput);
          field.clear();
          field.sendKeys(middleName);
     }
     public void enterLastname(String lastname){
          WebElement field = waitForVisible(lastNameInput);
          field.clear();
          field.sendKeys(lastname);
     }
     public void enterSuffix(String suffix){
          WebElement field = waitForVisible(suffixInput);
          field.clear();
          field.sendKeys(suffix);
     }
     public void enterEmailAddress(String emailAddress){
          WebElement field = waitForVisible(emailAdInput);
          field.clear();
          field.sendKeys(emailAddress);
     }
     public void enterContact(String contact){
          WebElement field = waitForVisible(contactNumInput);
          field.clear();
          field.sendKeys(contact);
     }
     public void chooseCategory(String category){
          WebElement field = waitForVisible(categoryDropdown);
          field.click();
          field.sendKeys("");
          waitForClickable(categoryChoice).click();
     }
     public void chooseType(String type) {
          WebElement field = waitForVisible(typeDropdown);
          field.click();
          field.sendKeys(type);
          waitForClickable(typeChoice).click();
     }
     public boolean selectProjectIsDisplayed(){
          return waitForVisible(selectProject).isDisplayed();
     }
     public void clickNextButton(){
          WebElement button = waitForClickable(nextButton);
                  button.click();
     }
     public void selectAll(){
          WebElement button = waitForClickable(selectButton);
          button.click();
     }
     public void unSelectAll(){
          WebElement button = waitForClickable(unselectButton);
          button.click();
     }
     public boolean overviewDisplay(){
          return waitForVisible(overview).isDisplayed();
     }

     public void clickSave(){
          WebElement button = waitForClickable(saveButon);
          button.click();
     }
     public boolean userInfoDisplay(){
          return waitForVisible(userInformation).isDisplayed();
     }
}

