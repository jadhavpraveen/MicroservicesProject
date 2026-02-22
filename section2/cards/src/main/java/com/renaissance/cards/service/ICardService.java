package com.renaissance.cards.service;

import com.renaissance.cards.dto.CardsDto;

public interface ICardService {
    /**
     *
     * @param mobileNumber - Mobile Number of the Customer
     */
    void createCard(String mobileNumber);

    /**
     *
     * @param mobileNumber - Mobile Number of the customer
     * @return Card Details based on a given mobileNumber
     */
    CardsDto fetchCard(String mobileNumber);

    /**
     *
     * @param cardsDto - Card Details
     * @return true if the update of card details is successful, else false
     */
    boolean updateCard(CardsDto cardsDto);

    /**
     *
     * @param mobileNumber - Input mobileNumber
     * @return true if the delete of card details is successful, else false
     */
    boolean deleteCard(String mobileNumber);
}
